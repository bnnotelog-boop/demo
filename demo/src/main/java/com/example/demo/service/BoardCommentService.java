package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.dto.BoardCommentDTO;

public interface BoardCommentService {
	
	// 댓글 등록 (생성된 댓글 번호 반환)
	Long register(BoardCommentDTO commentDTO);
	
}
