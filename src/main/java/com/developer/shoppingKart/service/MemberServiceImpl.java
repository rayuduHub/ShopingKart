package com.developer.shoppingKart.service;

import com.developer.shoppingKart.dto.MemberDto;
import com.developer.shoppingKart.entity.Member;
import com.developer.shoppingKart.repository.MemberRepository;
import com.developer.shoppingKart.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MemberServiceImpl implements MemberService {

    @Autowired
    private MemberRepository memberRepository;

    @Override
    public void addMember(MemberDto memberDto) {
        Member member = new Member();
        member.setMemberName(memberDto.getMemberName());
        member.setEmail(memberDto.getEmail());
        memberRepository.save(member);
    }

    @Override
    public List<MemberDto> getAllMembers() {
        return memberRepository.findAll().stream()
                .map(member -> {
                    MemberDto dto = new MemberDto();
                    dto.setMemberId(member.getMemberId());
                    dto.setMemberName(member.getMemberName());
                    dto.setEmail(member.getEmail());
                    return dto;
                })
                .collect(Collectors.toList());
    }
}