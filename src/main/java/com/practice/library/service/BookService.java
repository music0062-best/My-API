package com.practice.library.service;

import com.practice.library.dto.book.BookCreateRequest;
import com.practice.library.dto.book.BookResponse;
import com.practice.library.dto.book.BookUpdateRequest;
import com.practice.library.dto.common.PageResponse;
import com.practice.library.entity.Book;
import com.practice.library.exception.BusinessException;
import com.practice.library.exception.ResourceNotFoundException;
import com.practice.library.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor  // final 필드 생성자 자동 생성 (의존성 주입)
@Transactional(readOnly = true)  // 기본을 읽기 전용으로 — 성능 최적화
public class BookService {

    private final BookRepository bookRepository;

    // 도서 목록 조회 (검색어 + 페이지네이션)
    public PageResponse<BookResponse> getBooks(String keyword, Pageable pageable) {
        Page<Book> books;
        if (keyword != null && !keyword.isBlank()) {
            books = bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(
                    keyword, keyword, pageable);
        } else {
            books = bookRepository.findAll(pageable);
        }
        return PageResponse.from(books.map(BookResponse::from));
    }

    // 대출 가능한 도서만 조회
    public PageResponse<BookResponse> getAvailableBooks(Pageable pageable) {
        return PageResponse.from(
                bookRepository.findAvailableBooks(pageable).map(BookResponse::from));
    }

    // 단건 조회
    public BookResponse getBook(Long id) {
        Book book = findBookById(id);
        return BookResponse.from(book);
    }

    // 도서 등록
    @Transactional  // 쓰기 작업은 별도로 @Transactional 선언
    public BookResponse createBook(BookCreateRequest request) {
        if (bookRepository.existsByIsbn(request.getIsbn())) {
            throw new BusinessException("이미 등록된 ISBN입니다: " + request.getIsbn());
        }

        Book book = new Book(
                request.getTitle(),
                request.getAuthor(),
                request.getIsbn(),
                request.getPublishedYear()
        );

        return BookResponse.from(bookRepository.save(book));
    }

    // 도서 수정
    @Transactional
    public BookResponse updateBook(Long id, BookUpdateRequest request) {
        Book book = findBookById(id);

        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setPublishedYear(request.getPublishedYear());

        // save() 호출 불필요 — @Transactional 범위 내에서 변경 감지(dirty checking) 자동 처리
        return BookResponse.from(book);
    }

    // 도서 삭제
    @Transactional
    public void deleteBook(Long id) {
        Book book = findBookById(id);

        if (!book.isAvailable()) {
            throw new BusinessException("대출 중인 도서는 삭제할 수 없습니다.");
        }

        bookRepository.delete(book);
    }

    // 내부 공용 메서드 — 없으면 404 예외
    public Book findBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book", id));
    }
}
