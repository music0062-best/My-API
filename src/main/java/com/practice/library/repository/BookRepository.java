package com.practice.library.repository;

import com.practice.library.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

// JpaRepository<엔티티, PK타입> — 기본 CRUD 메서드 자동 제공
public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByIsbn(String isbn);

    // 제목 또는 저자로 검색 (대소문자 무시)
    // Spring Data JPA가 메서드명에서 쿼리를 자동 생성
    Page<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(
            String title, String author, Pageable pageable);

    // JPQL: 대출 가능한 도서만 조회
    @Query("SELECT b FROM Book b WHERE b.available = true")
    Page<Book> findAvailableBooks(Pageable pageable);

    boolean existsByIsbn(String isbn);
}
