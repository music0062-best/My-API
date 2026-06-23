package com.practice.library.dto.loan;

import com.practice.library.entity.Loan;
import com.practice.library.entity.LoanStatus;
import lombok.Getter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
public class LoanResponse {

    private final Long id;
    private final Long bookId;
    private final String bookTitle;
    private final Long memberId;
    private final String memberName;
    private final LocalDateTime loanedAt;
    private final LocalDate dueDate;
    private final LocalDateTime returnedAt;
    private final LoanStatus status;

    public static LoanResponse from(Loan loan) {
        return new LoanResponse(loan);
    }

    private LoanResponse(Loan loan) {
        this.id = loan.getId();
        this.bookId = loan.getBook().getId();
        this.bookTitle = loan.getBook().getTitle();
        this.memberId = loan.getMember().getId();
        this.memberName = loan.getMember().getName();
        this.loanedAt = loan.getLoanedAt();
        this.dueDate = loan.getDueDate();
        this.returnedAt = loan.getReturnedAt();
        this.status = loan.getStatus();
    }
}
