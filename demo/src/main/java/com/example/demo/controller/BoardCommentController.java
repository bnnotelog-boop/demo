package com.example.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import com.example.demo.dto.BoardCommentDTO;
import com.example.demo.service.BoardCommentService;

import lombok.RequiredArgsConstructor;

@RestController			//JAVA객체를 JSON 형식으로 변환; 화면전환용이 아닌 DB전송만을 사용하기에 @Controller가 아닌 RestController 사용
@RequestMapping("/comments")	// 공통 경로
@RequiredArgsConstructor		// final이 붙은 애들로 생성자 좀 만들어줘
public class BoardCommentController {
	
	private final BoardCommentService boardCommentService;
	
	// 댓글 등록 (POST)
	@PostMapping("/register")
	public ResponseEntity<Long> register(@RequestBody BoardCommentDTO commentDTO){
		Long savedId = boardCommentService.register(commentDTO);
		return new ResponseEntity<>(savedId, HttpStatus.OK);
	}

}
