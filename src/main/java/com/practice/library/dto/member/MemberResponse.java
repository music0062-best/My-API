package com.practice.library.dto.member;

import com.practice.library.entity.Member;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
public class MemberResponse {

    private final Long id;
    private final String name;
    private final String email;
    private final String phone;
    private final LocalDateTime registeredAt;

    public static MemberResponse from(Member member) {
        return new MemberResponse(member);
    }

    private MemberResponse(Member member) {
        this.id = member.getId();
        this.name = member.getName();
        this.email = member.getEmail();
        this.phone = member.getPhone();
        this.registeredAt = member.getRegisteredAt();
    }
}
