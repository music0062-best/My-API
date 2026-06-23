package com.practice.library.repository;

import com.practice.library.entity.Loan;
import com.practice.library.entity.LoanStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LoanRepository extends JpaRepository<Loan, Long> {

    // 특정 회원의 대출 목록
    Page<Loan> findByMemberId(Long memberId, Pageable pageable);

    // 특정 도서의 대출 이력
    Page<Loan> findByBookId(Long bookId, Pageable pageable);

    // 특정 도서의 현재 활성 대출 (중복 대출 방지 검사용)
    boolean existsByBookIdAndStatus(Long bookId, LoanStatus status);

    // 연체 중인 대출 조회 (반납일 초과 & 미반납)
    @Query("SELECT l FROM Loan l WHERE l.status = 'ACTIVE' AND l.dueDate < CURRENT_DATE")
    List<Loan> findOverdueLoans();
}
