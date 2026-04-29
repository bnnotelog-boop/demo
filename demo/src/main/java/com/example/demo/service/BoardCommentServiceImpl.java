package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.dto.BoardCommentDTO;
import com.example.demo.mapper.BoardCommentMapper;

import lombok.RequiredArgsConstructor;

@Service	// 나 스프링 빈이야?
@RequiredArgsConstructor
public class BoardCommentServiceImpl implements BoardCommentService {
	
	private final BoardCommentMapper commentMapper;

	@Override
	public Long register(BoardCommentDTO commentDTO) {
		commentMapper.insert(commentDTO);
		return commentDTO.getId();
	}

}
