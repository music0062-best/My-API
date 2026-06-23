package com.practice.library.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("도서관 관리 API")
                        .description("""
                                REST API 학습용 도서관 관리 시스템

                                ## 주요 기능
                                - 도서 CRUD (등록/조회/수정/삭제)
                                - 회원 CRUD
                                - 대출/반납 관리
                                - 검색, 페이지네이션, 필터링
                                """)
                        .version("v1.0.0")
                        .contact(new Contact().name("API Practice"))
                );
    }
}
