package com.practice.library.dto.loan;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Getter
@NoArgsConstructor
public class LoanCreateRequest {

    @NotNull(message = "도서 ID는 필수입니다.")
    private Long bookId;

    @NotNull(message = "회원 ID는 필수입니다.")
    private Long memberId;

    @NotNull(message = "반납 예정일은 필수입니다.")
    @Future(message = "반납 예정일은 오늘 이후여야 합니다.")
    private LocalDate dueDate;
}
