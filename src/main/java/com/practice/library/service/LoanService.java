package com.practice.library.service;

import com.practice.library.dto.common.PageResponse;
import com.practice.library.dto.loan.LoanCreateRequest;
import com.practice.library.dto.loan.LoanResponse;
import com.practice.library.entity.Book;
import com.practice.library.entity.Loan;
import com.practice.library.entity.LoanStatus;
import com.practice.library.entity.Member;
import com.practice.library.exception.BusinessException;
import com.practice.library.exception.ResourceNotFoundException;
import com.practice.library.repository.LoanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class LoanService {

    private final LoanRepository loanRepository;
    private final BookService bookService;
    private final MemberService memberService;

    public PageResponse<LoanResponse> getLoans(Pageable pageable) {
        return PageResponse.from(
                loanRepository.findAll(pageable).map(LoanResponse::from));
    }

    public LoanResponse getLoan(Long id) {
        return LoanResponse.from(findLoanById(id));
    }

    public PageResponse<LoanResponse> getLoansByMember(Long memberId, Pageable pageable) {
        memberService.findMemberById(memberId);  // 회원 존재 여부 검증
        return PageResponse.from(
                loanRepository.findByMemberId(memberId, pageable).map(LoanResponse::from));
    }

    public PageResponse<LoanResponse> getLoansByBook(Long bookId, Pageable pageable) {
        bookService.findBookById(bookId);  // 도서 존재 여부 검증
        return PageResponse.from(
                loanRepository.findByBookId(bookId, pageable).map(LoanResponse::from));
    }

    public List<LoanResponse> getOverdueLoans() {
        return loanRepository.findOverdueLoans().stream()
                .map(LoanResponse::from)
                .toList();
    }

    @Transactional
    public LoanResponse createLoan(LoanCreateRequest request) {
        Book book = bookService.findBookById(request.getBookId());
        Member member = memberService.findMemberById(request.getMemberId());

        // 비즈니스 규칙 검증
        if (!book.isAvailable()) {
            throw new BusinessException("현재 대출 불가능한 도서입니다.");
        }

        if (loanRepository.existsByBookIdAndStatus(book.getId(), LoanStatus.ACTIVE)) {
            throw new BusinessException("이미 대출 중인 도서입니다.");
        }

        // 도서 상태 변경
        book.setAvailable(false);

        Loan loan = new Loan(book, member, request.getDueDate());
        return LoanResponse.from(loanRepository.save(loan));
    }

    @Transactional
    public LoanResponse returnBook(Long loanId) {
        Loan loan = findLoanById(loanId);

        if (loan.getStatus() == LoanStatus.RETURNED) {
            throw new BusinessException("이미 반납된 대출입니다.");
        }

        // 도서 상태 복구
        loan.getBook().setAvailable(true);
        loan.returnBook();

        return LoanResponse.from(loan);
    }

    private Loan findLoanById(Long id) {
        return loanRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan", id));
    }
}
