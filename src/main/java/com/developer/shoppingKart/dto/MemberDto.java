package com.developer.shoppingKart.dto;

import lombok.Data;

@Data
public class MemberDto {
    private Integer memberId;
    private String memberName;
    private String email;
}