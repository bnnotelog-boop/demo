package com.example.demo.service;

import com.example.demo.dto.MemberDTO;
import com.example.demo.mapper.MemberMapper;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class PrincipalDetailsService implements UserDetailsService {

    private final MemberMapper memberMapper;

    public PrincipalDetailsService(MemberMapper memberMapper) {
        this.memberMapper = memberMapper;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. DB에서 사용자 조회 (아까 만든 Mapper 활용)
        MemberDTO member = memberMapper.findByUserId(username); // findByUserId 쿼리 추가 필요!

        if (member == null) {
            throw new UsernameNotFoundException("사용자를 찾을 수 없습니다: " + username);
        }

        // 2. 시큐리티 전용 User 객체로 변환하여 리턴
        return User.builder()
                .username(member.getUserId())
                .password(member.getPassword()) // DB에 암호화된 비번
                .roles(member.getRole().replace("ROLE_", "")) // 'ROLE_USER' -> 'USER'
                .build();
    }
}