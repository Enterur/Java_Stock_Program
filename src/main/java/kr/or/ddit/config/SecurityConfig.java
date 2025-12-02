package kr.or.ddit.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration // 해당 클래스가 스프링 설정 파일임을 나타냄
@EnableWebSecurity // 스프링 시큐리티를 활성화함
public class SecurityConfig {
    // 1. 보안 필터 체인 설정
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http
                .csrf(csrf -> csrf.disable()) // CSRF 보호 비활성화
                .authorizeHttpRequests(authorize -> authorize
                        // 회원가입 API와 주식 데이터 조회는 인증 없이 접근 허용
                        .requestMatchers("/api/auth/register", "/api/stock/**").permitAll()
                        // 나머지 모든 요청은 반드시 인증(로그인)이 필요
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form.disable()) // HTML 폼 기반 로그인은 일단 비활성화
                .httpBasic(httpBasic -> httpBasic.disable()); // HTTP 기본 인증 비활성화
        return http.build();
    }

    // 2. 비밀번호 암호화 빈(Bean) 등록
    @Bean
    public PasswordEncoder passwordEncoder() {
        // 비밀번호를 안전하게 암호화/복호화 하는 인코더 (Spring Security의 표준)
        return new BCryptPasswordEncoder();
    }
}
