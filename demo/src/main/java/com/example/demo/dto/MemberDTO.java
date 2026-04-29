package com.example.demo.dto;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class MemberDTO {
    private Long memberNo;
    private String userId;
    private String password;
    private String name;
    private String email;
    private String role;
    private String enabled;
    private LocalDateTime createdAt;
}