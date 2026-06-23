package com.practice.library.dto.book;

import com.practice.library.entity.Book;
import lombok.Getter;

// 도서 응답 DTO — 클라이언트에게 반환하는 데이터 (Entity를 직접 노출하지 않음)
@Getter
public class BookResponse {

    private final Long id;
    private final String title;
    private final String author;
    private final String isbn;
    private final Integer publishedYear;
    private final boolean available;

    // Entity → DTO 변환 (정적 팩토리 메서드 패턴)
    public static BookResponse from(Book book) {
        BookResponse response = new BookResponse(book);
        return response;
    }

    private BookResponse(Book book) {
        this.id = book.getId();
        this.title = book.getTitle();
        this.author = book.getAuthor();
        this.isbn = book.getIsbn();
        this.publishedYear = book.getPublishedYear();
        this.available = book.isAvailable();
    }
}
