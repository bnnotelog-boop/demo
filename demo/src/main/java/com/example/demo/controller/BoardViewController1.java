/*
 * package com.example.demo.controller;
 * 
 * import java.util.List;
 * 
 * import org.springframework.beans.factory.annotation.Autowired; import
 * org.springframework.stereotype.Controller; // RestController가 아닙니다! import
 * org.springframework.ui.Model; import
 * org.springframework.web.bind.annotation.GetMapping; import
 * org.springframework.web.bind.annotation.PathVariable; import
 * org.springframework.web.bind.annotation.PostMapping;
 * 
 * import com.example.demo.dto.BoardDTO; import
 * com.example.demo.mapper.BoardMapper;
 * 
 * @Controller public class BoardViewController1 {
 * 
 * @Autowired private BoardMapper boardMapper;
 * 
 * // 접속 주소는 /board 로 하겠습니다.
 * 
 * @GetMapping("/board") public String boardList(Model model) { // 1. DB에서 게시글
 * 목록 가져오기 List<BoardDTO> list = boardMapper.getBoardList();
 * 
 * // 2. 화면(HTML)에 넘겨줄 데이터 담기 (과거 request.setAttribute 역할) // "boardList"라는 이름표를
 * 붙여서 넘깁니다. model.addAttribute("boardList", list);
 * 
 * // 3. 보여줄 HTML 파일 이름 리턴 (확장자 .html은 생략) return "boardList"; }
 * 
 * // 1. 글쓰기 화면 보여주기 (단순 화면 이동)
 * 
 * @GetMapping("/board/write") public String writeForm() { return "boardWrite";
 * }
 * 
 * // 2. 글쓰기 버튼 눌렀을 때 DB에 저장하기
 * 
 * @PostMapping("/board/write") public String write(BoardDTO board) { // 놀랍게도
 * 화면에서 입력한 name 속성들이 BoardDTO에 알아서 쏙쏙 들어옵니다! boardMapper.insertBoard(board);
 * 
 * // 저장이 끝나면 다시 게시판 목록 주소로 강제 이동! (과거 sendRedirect 역할) return
 * "redirect:/board"; }
 * 
 * // 3. 글 상세보기 화면
 * 
 * @GetMapping("/board/{id}") public String detail(@PathVariable("id") Long id,
 * Model model) { // 주소창에 적힌 id값을 받아서 DB에서 글을 찾아옵니다. BoardDTO board =
 * boardMapper.getBoardDetail(id); model.addAttribute("board", board); return
 * "boardDetail"; }
 * 
 * // 1. 수정 페이지 이동 (상세보기와 비슷하지만 수정용 폼으로 이동)
 * 
 * @GetMapping("/board/edit/{id}") public String editForm(@PathVariable("id")
 * Long id, Model model) { BoardDTO board = boardMapper.getBoardDetail(id);
 * model.addAttribute("board", board); return "boardEdit"; // boardEdit.html 리턴
 * }
 * 
 * // 2. 수정 실행
 * 
 * @PostMapping("/board/update") public String updateBoard(BoardDTO board) {
 * boardMapper.updateBoard(board); return "redirect:/board/" + board.getId(); //
 * 수정 후 상세페이지로 이동 }
 * 
 * // 3. 삭제 실행
 * 
 * @PostMapping("/board/delete/{id}") public String
 * deleteBoard(@PathVariable("id") Long id) { boardMapper.deleteBoard(id);
 * return "redirect:/board"; // 삭제 후 목록으로 이동 } }
 */