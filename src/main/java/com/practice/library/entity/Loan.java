package com.practice.library.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "loan")
@Getter @Setter
@NoArgsConstructor
public class Loan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // N:1 관계 — 여러 대출이 하나의 도서를 참조
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_id", nullable = false)
    private Book book;

    // N:1 관계 — 여러 대출이 하나의 회원을 참조
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Column(name = "loaned_at", nullable = false)
    private LocalDateTime loanedAt;

    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    // 반납 전에는 null
    @Column(name = "returned_at")
    private LocalDateTime returnedAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private LoanStatus status = LoanStatus.ACTIVE;

    public Loan(Book book, Member member, LocalDate dueDate) {
        this.book = book;
        this.member = member;
        this.loanedAt = LocalDateTime.now();
        this.dueDate = dueDate;
    }

    public void returnBook() {
        this.status = LoanStatus.RETURNED;
        this.returnedAt = LocalDateTime.now();
    }
}
