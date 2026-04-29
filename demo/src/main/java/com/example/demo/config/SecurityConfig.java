package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity // 스프링 시큐리티 활성화
public class SecurityConfig {

    // 1. 비밀번호 암호화 빈 등록 (Service에서 주입받아 사용)
    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // 2. HTTP 보안 설정
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // 테스트를 위해 CSRF 잠시 비활성화
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/join", "/board", "/css/**", "/js/**").permitAll() // 누구나 접근 가능
                .anyRequest().authenticated() // 그 외 나머지는 로그인 필요
            )
            .formLogin(login -> login
                .loginPage("/login") // 로그인 페이지 경로 (나중에 만들 예정)
                .defaultSuccessUrl("/board") // 로그인 성공 시 이동할 곳
                .permitAll()
            )// SecurityConfig.java 내 filterChain 메서드 수정
            .logout(logout -> logout
                .logoutUrl("/logout")            // 로그아웃 처리 URL
                .logoutSuccessUrl("/board")      // 로그아웃 성공 시 이동할 페이지
                .invalidateHttpSession(true)     // 세션 삭제
                .deleteCookies("JSESSIONID")     // 쿠키 삭제
            );
        
        return http.build();
    }
}