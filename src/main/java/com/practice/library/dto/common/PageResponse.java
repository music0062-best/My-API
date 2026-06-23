package com.practice.library.dto.common;

import lombok.Getter;
import org.springframework.data.domain.Page;

import java.util.List;

// 페이지네이션 응답 공통 포맷
@Getter
public class PageResponse<T> {

    private final List<T> content;      // 현재 페이지 데이터
    private final int page;             // 현재 페이지 번호 (0부터)
    private final int size;             // 페이지 크기
    private final long totalElements;   // 전체 데이터 수
    private final int totalPages;       // 전체 페이지 수
    private final boolean last;         // 마지막 페이지 여부

    public static <T> PageResponse<T> from(Page<T> page) {
        return new PageResponse<>(page);
    }

    private PageResponse(Page<T> page) {
        this.content = page.getContent();
        this.page = page.getNumber();
        this.size = page.getSize();
        this.totalElements = page.getTotalElements();
        this.totalPages = page.getTotalPages();
        this.last = page.isLast();
    }
}
