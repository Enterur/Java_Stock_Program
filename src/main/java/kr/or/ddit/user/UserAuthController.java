package kr.or.ddit.user;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth") // 기본 경로 설정
@RequiredArgsConstructor
public class UserAuthController {
    private final UserService userService;

    // Post 요청: 회원가입 API
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserRegisterRequest request) {
        try {
            User newUser = userService.registerUser(request);

            // 성공 응답(DB에 저장된 사용자 이름 반환)
            return new ResponseEntity<>("회원가입 성공: " + newUser.getUsername(), HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            // 사용자 이름 중복 등의 실패 응답
            return new ResponseEntity<>(e.getMessage(), HttpStatus.CONFLICT);
        }
    }
    /* 로그인 API는 Spring Security가 처리하거나 별도의 로직이 필요
    여기서는 Security 설정을 통해 기본 로그인 처리를 맡깁니다. */
}