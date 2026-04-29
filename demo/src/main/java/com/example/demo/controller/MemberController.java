package com.example.demo.controller;

import com.example.demo.dto.MemberDTO;
import com.example.demo.service.MemberService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MemberController {

    private final MemberService memberService;

    public MemberController(MemberService memberService) {
        this.memberService = memberService;
    }

    @GetMapping("/join")
    public String joinForm() {
        return "join"; // join.html로 이동
    }

    @PostMapping("/join")
    public String join(MemberDTO member) {
        memberService.join(member);
        return "redirect:/login"; // 가입 후 로그인 페이지로 리다이렉트
    }
    
    @GetMapping("/login")
    public String loginForm() {
        return "login"; // login.html 리턴
    }
}