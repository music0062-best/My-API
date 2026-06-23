package com.practice.library.dto.book;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

// 도서 수정 요청 — ISBN은 변경 불가하므로 포함하지 않음
@Getter
@NoArgsConstructor
public class BookUpdateRequest {

    @NotBlank(message = "제목은 필수입니다.")
    private String title;

    @NotBlank(message = "저자는 필수입니다.")
    private String author;

    @Min(value = 1000, message = "출판 연도는 1000년 이후여야 합니다.")
    @Max(value = 2100, message = "출판 연도가 올바르지 않습니다.")
    private Integer publishedYear;
}
