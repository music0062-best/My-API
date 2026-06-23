package com.practice.library.controller;

import com.practice.library.dto.common.PageResponse;
import com.practice.library.dto.book.BookResponse;
import com.practice.library.exception.BusinessException;
import com.practice.library.exception.ResourceNotFoundException;
import com.practice.library.service.BookService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.willThrow;
import static org.mockito.Mockito.mock;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

// @WebMvcTest: 컨트롤러 계층만 테스트 (DB, 서비스 불필요 — MockBean으로 대체)
@WebMvcTest(BookController.class)
class BookControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BookService bookService;

    @Test
    @DisplayName("도서 목록 조회 - 200 OK 반환")
    void getBooks_returnsOk() throws Exception {
        PageResponse<BookResponse> response = PageResponse.from(
                new PageImpl<>(List.of(), Pageable.unpaged(), 0));
        given(bookService.getBooks(any(), any())).willReturn(response);

        mockMvc.perform(get("/api/books"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalElements").value(0));
    }

    @Test
    @DisplayName("존재하지 않는 도서 조회 - 404 반환")
    void getBook_notFound_returns404() throws Exception {
        given(bookService.getBook(anyLong()))
                .willThrow(new ResourceNotFoundException("Book", 999L));

        mockMvc.perform(get("/api/books/999"))
                .andDo(print())
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    @DisplayName("도서 등록 - 필수 필드 누락 시 400 반환")
    void createBook_missingTitle_returns400() throws Exception {
        String requestBody = """
                {
                    "author": "테스트 저자",
                    "isbn": "978-0000000000"
                }
                """;

        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.errors").isArray());
    }

    @Test
    @DisplayName("도서 등록 성공 - 201 반환")
    void createBook_success_returns201() throws Exception {
        String requestBody = """
                {
                    "title": "테스트 도서",
                    "author": "테스트 저자",
                    "isbn": "978-0000000001",
                    "publishedYear": 2024
                }
                """;

        given(bookService.createBook(any())).willReturn(mock(BookResponse.class));

        mockMvc.perform(post("/api/books")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestBody))
                .andDo(print())
                .andExpect(status().isCreated());
    }

    @Test
    @DisplayName("대출 중인 도서 삭제 시도 - 400 반환")
    void deleteBook_unavailable_returns400() throws Exception {
        // void 메서드에 예외를 주입할 때는 willThrow(...).given(...) 패턴 사용
        willThrow(new BusinessException("대출 중인 도서는 삭제할 수 없습니다."))
                .given(bookService).deleteBook(anyLong());

        mockMvc.perform(delete("/api/books/1"))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("대출 중인 도서는 삭제할 수 없습니다."));
    }

    @Test
    @DisplayName("도서 삭제 성공 - 204 No Content 반환")
    void deleteBook_success_returns204() throws Exception {
        mockMvc.perform(delete("/api/books/1"))
                .andDo(print())
                .andExpect(status().isNoContent());
    }
}
