package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.BoardDTO;
import com.example.demo.mapper.BoardMapper;

@Service
@Transactional(readOnly = true) // 기본적으로 읽기 전용으로 설정 (성능 최적화)
public class BoardService {

    private final BoardMapper boardMapper;

    // 생성자 주입 (Lombok의 @RequiredArgsConstructor를 써도 됩니다)
    public BoardService(BoardMapper boardMapper) {
        this.boardMapper = boardMapper;
    }

    public List<BoardDTO> findAll() {
    	//System.out.println("TEST");
        return boardMapper.getBoardList();
    }

    public BoardDTO findById(Long id) {
        return boardMapper.getBoardDetail(id);
    }

    @Transactional // 쓰기 작업이므로 별도의 트랜잭션 적용
    public void save(BoardDTO board) {
        boardMapper.insertBoard(board);
    }

    @Transactional
    public void update(BoardDTO board) {
        boardMapper.updateBoard(board);
    }

    @Transactional
    public void delete(Long id) {
        boardMapper.deleteBoard(id);
    }
}