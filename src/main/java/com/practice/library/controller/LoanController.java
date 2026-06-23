package com.practice.library.controller;

import com.practice.library.dto.common.PageResponse;
import com.practice.library.dto.loan.LoanCreateRequest;
import com.practice.library.dto.loan.LoanResponse;
import com.practice.library.service.LoanService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@Tag(name = "Loan API", description = "대출/반납 관리 API")
public class LoanController {

    private final LoanService loanService;

    @GetMapping("/api/loans")
    @Operation(summary = "전체 대출 목록 조회")
    public ResponseEntity<PageResponse<LoanResponse>> getLoans(
            @PageableDefault(size = 10, sort = "loanedAt", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ResponseEntity.ok(loanService.getLoans(pageable));
    }

    @GetMapping("/api/loans/{id}")
    @Operation(summary = "대출 단건 조회")
    public ResponseEntity<LoanResponse> getLoan(@PathVariable Long id) {
        return ResponseEntity.ok(loanService.getLoan(id));
    }

    // 중첩 리소스 URI: /api/members/{memberId}/loans
    @GetMapping("/api/members/{memberId}/loans")
    @Operation(summary = "특정 회원의 대출 목록")
    public ResponseEntity<PageResponse<LoanResponse>> getLoansByMember(
            @PathVariable Long memberId,
            @PageableDefault(size = 10) Pageable pageable
    ) {
        return ResponseEntity.ok(loanService.getLoansByMember(memberId, pageable));
    }

    // 중첩 리소스 URI: /api/books/{bookId}/loans
    @GetMapping("/api/books/{bookId}/loans")
    @Operation(summary = "특정 도서의 대출 이력")
    public ResponseEntity<PageResponse<LoanResponse>> getLoansByBook(
            @PathVariable Long bookId,
            @PageableDefault(size = 10) Pageable pageable
    ) {
        return ResponseEntity.ok(loanService.getLoansByBook(bookId, pageable));
    }

    @GetMapping("/api/loans/overdue")
    @Operation(summary = "연체 중인 대출 목록")
    public ResponseEntity<List<LoanResponse>> getOverdueLoans() {
        return ResponseEntity.ok(loanService.getOverdueLoans());
    }

    @PostMapping("/api/loans")
    @Operation(summary = "도서 대출")
    public ResponseEntity<LoanResponse> createLoan(
            @Valid @RequestBody LoanCreateRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(loanService.createLoan(request));
    }

    // PUT /api/loans/{id}/return — 반납 처리 (리소스의 상태 변경)
    @PutMapping("/api/loans/{id}/return")
    @Operation(summary = "도서 반납")
    public ResponseEntity<LoanResponse> returnBook(@PathVariable Long id) {
        return ResponseEntity.ok(loanService.returnBook(id));
    }
}
