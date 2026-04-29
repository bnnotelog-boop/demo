package com.example.demo.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.example.demo.dto.BoardCommentDTO;

@Mapper // "나 마이바티스 매퍼야!"
public interface BoardCommentMapper {
	void insert(BoardCommentDTO commentDTO);
}
