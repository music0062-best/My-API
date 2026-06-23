package com.practice.library.service;

import com.practice.library.dto.common.PageResponse;
import com.practice.library.dto.member.MemberCreateRequest;
import com.practice.library.dto.member.MemberResponse;
import com.practice.library.dto.member.MemberUpdateRequest;
import com.practice.library.entity.Member;
import com.practice.library.exception.BusinessException;
import com.practice.library.exception.ResourceNotFoundException;
import com.practice.library.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository memberRepository;

    public PageResponse<MemberResponse> getMembers(String name, Pageable pageable) {
        if (name != null && !name.isBlank()) {
            return PageResponse.from(
                    memberRepository.findByNameContainingIgnoreCase(name, pageable)
                            .map(MemberResponse::from));
        }
        return PageResponse.from(
                memberRepository.findAll(pageable).map(MemberResponse::from));
    }

    public MemberResponse getMember(Long id) {
        return MemberResponse.from(findMemberById(id));
    }

    @Transactional
    public MemberResponse createMember(MemberCreateRequest request) {
        if (memberRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("이미 등록된 이메일입니다: " + request.getEmail());
        }

        Member member = new Member(request.getName(), request.getEmail(), request.getPhone());
        return MemberResponse.from(memberRepository.save(member));
    }

    @Transactional
    public MemberResponse updateMember(Long id, MemberUpdateRequest request) {
        Member member = findMemberById(id);
        member.setName(request.getName());
        member.setPhone(request.getPhone());
        return MemberResponse.from(member);
    }

    @Transactional
    public void deleteMember(Long id) {
        Member member = findMemberById(id);
        memberRepository.delete(member);
    }

    public Member findMemberById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member", id));
    }
}
