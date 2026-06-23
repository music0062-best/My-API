-- 샘플 도서 데이터
INSERT INTO book (title, author, isbn, published_year, available) VALUES
    ('Clean Code', 'Robert C. Martin', '978-0132350884', 2008, true),
    ('Effective Java', 'Joshua Bloch', '978-0134685991', 2018, true),
    ('Design Patterns', 'Gang of Four', '978-0201633610', 1994, true),
    ('Spring in Action', 'Craig Walls', '978-1617294945', 2022, true),
    ('The Pragmatic Programmer', 'David Thomas', '978-0135957059', 2019, true);

-- 샘플 회원 데이터
INSERT INTO member (name, email, phone, registered_at) VALUES
    ('김철수', 'chulsoo@example.com', '010-1234-5678', NOW()),
    ('이영희', 'younghee@example.com', '010-9876-5432', NOW()),
    ('박민준', 'minjun@example.com', '010-5555-1234', NOW());
