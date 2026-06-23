package com.practice.library.controller;

import com.practice.library.dto.book.BookCreateRequest;
import com.practice.library.dto.book.BookResponse;
import com.practice.library.dto.book.BookUpdateRequest;
import com.practice.library.dto.common.PageResponse;
import com.practice.library.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
@Tag(name = "Book API", description = "도서 관리 API")
public class BookController {

    private final BookService bookService;

    @GetMapping
    @Operation(summary = "도서 목록 조회", description = "전체 도서 목록을 페이지네이션으로 조회합니다. keyword로 제목/저자 검색 가능.")
    public ResponseEntity<PageResponse<BookResponse>> getBooks(
            @Parameter(description = "검색 키워드 (제목 또는 저자)")
            @RequestParam(required = false) String keyword,
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ResponseEntity.ok(bookService.getBooks(keyword, pageable));
    }

    @GetMapping("/available")
    @Operation(summary = "대출 가능 도서 조회")
    public ResponseEntity<PageResponse<BookResponse>> getAvailableBooks(
            @PageableDefault(size = 10) Pageable pageable
    ) {
        return ResponseEntity.ok(bookService.getAvailableBooks(pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "도서 단건 조회")
    public ResponseEntity<BookResponse> getBook(
            @Parameter(description = "도서 ID") @PathVariable Long id
    ) {
        return ResponseEntity.ok(bookService.getBook(id));
    }

    @PostMapping
    @Operation(summary = "도서 등록")
    // 201 Created: 리소스 생성 성공 시 사용
    public ResponseEntity<BookResponse> createBook(
            @Valid @RequestBody BookCreateRequest request
    ) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookService.createBook(request));
    }

    @PutMapping("/{id}")
    @Operation(summary = "도서 수정")
    public ResponseEntity<BookResponse> updateBook(
            @PathVariable Long id,
            @Valid @RequestBody BookUpdateRequest request
    ) {
        return ResponseEntity.ok(bookService.updateBook(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "도서 삭제")
    // 204 No Content: 삭제 성공 시 응답 바디 없음
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}
