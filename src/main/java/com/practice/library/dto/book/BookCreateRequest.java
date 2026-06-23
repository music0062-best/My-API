package com.practice.library.dto.book;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

// 도서 등록 요청 DTO — 클라이언트로부터 받는 데이터
@Getter
@NoArgsConstructor
public class BookCreateRequest {

    @NotBlank(message = "제목은 필수입니다.")
    private String title;

    @NotBlank(message = "저자는 필수입니다.")
    private String author;

    @NotBlank(message = "ISBN은 필수입니다.")
    @Size(min = 10, max = 20, message = "ISBN은 10~20자 사이여야 합니다.")
    private String isbn;

    @Min(value = 1000, message = "출판 연도는 1000년 이후여야 합니다.")
    @Max(value = 2100, message = "출판 연도가 올바르지 않습니다.")
    private Integer publishedYear;
}
