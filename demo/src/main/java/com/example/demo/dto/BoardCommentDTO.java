package com.example.demo.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BoardCommentDTO {
	private Long id;			// 댓글 일렬번호
	private Long boardId; 		// 게시글 일렬번호
	private Long parentId; 		// 상위 댓글 일렬번호
	private String content; 		// 댓글 내용
	private String writer;	 	// 작성자
	private int depth;	 		// 댓글 깊이
	private LocalDateTime regdate;	 	// 작성일
	private LocalDateTime updatedate;	// 수정일
	private String isDeleted;			// 삭제여부

}



/*
 * import lombok.AllArgsConstructor; import lombok.Builder; import lombok.Data;
 * import lombok.NoArgsConstructor; import java.time.LocalDateTime;
 * 
 * @Data
 * 
 * @Builder
 * 
 * @NoArgsConstructor
 * 
 * @AllArgsConstructor public class CommentDTO {
 * 
 * private Long id; // 댓글 일렬번호 
 * private Long boardId; // 게시글 일렬번호 
 * private Long parentId; // 상위 댓글 번호 (대댓글일 때 사용) 
 * private String content; // 댓글 내용 
 * private String writer; // 작성자 
 * private int depth; // 댓글 깊이 (0: 댓글, 1: 대댓글) 
 * private LocalDateTime regDate; // 작성일 
 * private LocalDateTime updateDate; // 수정일
 * private String isDeleted; // 삭제여부 ('N', 'Y')
 * 
 * // 추가로 있으면 좋은 필드 (작성자 본인 확인용) private boolean isOwner; }
 */