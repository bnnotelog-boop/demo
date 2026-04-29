package com.example.demo.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.BoardDTO;
import com.example.demo.mapper.BoardMapper;
import com.example.demo.mapper.TestMapper;

@RestController
public class HelloController {

    // 우리가 방금 만든 BoardMapper 주입!
    @Autowired
    private BoardMapper boardMapper;
    // 방금 만든 매퍼를 스프링이 알아서 주입(DI) 해줍니다! (과거 빈 등록의 추억...)
    @Autowired
    private TestMapper testMapper;

    @GetMapping("/hello")
    public String hello() {
        return "안녕하세요! 2년 만에 돌아온 Java 백엔드 개발자입니다!";
    }

    // 새로운 주소 추가!
    @GetMapping("/time")
    public String time() {
        String dbTime = testMapper.getOracleTime();
        return "현재 오라클 DB의 시간은: " + dbTime + " 입니다. DB 연결 대성공!";
    }
    
    // 새로운 게시판 목록 API!
    @GetMapping("/board/list")
    public List<BoardDTO> getBoardList() {
        // Mapper를 통해 오라클에서 데이터 꺼내오기
        List<BoardDTO> list = boardMapper.getBoardList();
        return list; // 꺼낸 데이터를 그냥 리턴하면 끝! (알아서 JSON으로 바뀜)
    }
}