package com.example.demo.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;

import com.example.demo.dto.BoardDTO;

@Mapper
public interface BoardMapper {
    List<BoardDTO> getBoardList(); // 게시글 목록 가져오기
    
    BoardDTO getBoardDetail(Long id); // 글 상세보기 (하나만 가져오니까 DTO)
    void insertBoard(BoardDTO board); // 글쓰기 (화면에서 입력한 DTO를 통째로 던짐)
    
    void updateBoard(BoardDTO board); // 게시글 수정
    void deleteBoard(Long id);        // 게시글 삭제
}