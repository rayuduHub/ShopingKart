package com.developer.shoppingKart.service;

import com.developer.shoppingKart.dto.MemberDto;
import java.util.List;

public interface MemberService {
    void addMember(MemberDto memberDto);
    List<MemberDto> getAllMembers();
}