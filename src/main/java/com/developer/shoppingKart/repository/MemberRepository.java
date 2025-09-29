package com.developer.shoppingKart.repository;

import com.developer.shoppingKart.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemberRepository extends JpaRepository<Member, Integer> {
}