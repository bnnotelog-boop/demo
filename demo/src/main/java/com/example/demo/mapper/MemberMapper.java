package com.example.demo.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.example.demo.dto.MemberDTO;

@Mapper
public interface MemberMapper {
    void insertMember(MemberDTO member); // 회원 정보 저장
    int checkId(String userId);          // 아이디 중복 체크 (선택 사항)
    MemberDTO findByUserId(String userId);
}