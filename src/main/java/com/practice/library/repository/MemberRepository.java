package com.practice.library.repository;

import com.practice.library.entity.Member;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MemberRepository extends JpaRepository<Member, Long> {

    Optional<Member> findByEmail(String email);

    Page<Member> findByNameContainingIgnoreCase(String name, Pageable pageable);

    boolean existsByEmail(String email);
}
