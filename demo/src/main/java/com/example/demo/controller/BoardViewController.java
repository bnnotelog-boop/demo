package com.example.demo.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller; // RestController가 아닙니다!
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.dto.BoardDTO;
import com.example.demo.service.BoardService;
@Controller
public class BoardViewController {

    private final BoardService boardService;

    // BoardMapper 대신 BoardService를 주입받습니다.
    public BoardViewController(BoardService boardService) {
        this.boardService = boardService;
    }

    @GetMapping("/board")
    public String list(Model model) {
        model.addAttribute("boardList", boardService.findAll());
        return "boardList";
    }

    @GetMapping("/board/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("board", boardService.findById(id));
        return "boardDetail";
    }

    // 1. 글쓰기 화면 보여주기 (단순 화면 이동)
     
    @GetMapping("/board/write") 
    public String writeForm() { 
    	return "boardWrite";
    }
     
    // 2. 글쓰기 버튼 눌렀을 때 DB에 저장하기
     
    @PostMapping("/board/write")
    public String write(BoardDTO board, @AuthenticationPrincipal User user) {
    	board.setWriter(user.getUsername());
        boardService.save(board);
        return "redirect:/board";
    }

    @GetMapping("/board/edit/{id}")
    public String editForm(@PathVariable("id") Long id, @AuthenticationPrincipal User user, Model model, RedirectAttributes rttr) {
    	//게시글 정보 조회
    	BoardDTO board = boardService.findById(id);
    	
    	// 보안체크 작성자 확인
    	if(board == null || !board.getWriter().equals(user.getUsername())) {
    		rttr.addFlashAttribute("error", "본인 글만 수정할 수 있습니다.");
    		return "redirect:/board";
    	}
    	
    	//model.addAttribute("board", boardService.findById(id));
        model.addAttribute("board", board);
        return "boardEdit";
    }

    @PostMapping("/board/update")
    public String update(BoardDTO board, @AuthenticationPrincipal User user, RedirectAttributes rttr) {
    	// 작성자 정보 재조회 (조작가능성 대비)
    	BoardDTO originalBoard = boardService.findById(board.getId());
    	
    	if(originalBoard == null || !originalBoard.getWriter().equals(user.getUsername())){
    		rttr.addFlashAttribute("error", "수정 권한이 없습니다.");
    		return "redirect:/board";
    	};
    	
        boardService.update(board);
        return "redirect:/board/" + board.getId();
    }

    @PostMapping("/board/delete")
    public String delete(@RequestParam("id") Long id, @AuthenticationPrincipal User user, RedirectAttributes rttr) {
    	// 게시글 정보 조회
    	BoardDTO board = boardService.findById(id);
    	
    	// 작성자 비교
    	if(board == null || !board.getWriter().equals(user.getUsername())) {
    		rttr.addFlashAttribute("error", "본인만 삭제할 수 있습니다.");
    		return "redirect:/board";
    	}
    	
        boardService.delete(id);
        rttr.addFlashAttribute("message","삭제되었습니다.");
        
        return "redirect:/board";
    }
}