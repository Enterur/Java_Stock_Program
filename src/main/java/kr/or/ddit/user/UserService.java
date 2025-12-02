package kr.or.ddit.user;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor // final 필드를 사용하는 생성자를 자동으로 만들어주는 Lombok 어노테이션
public class UserService implements UserDetailsService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder; // SecurityConfig에서 Bean으로 등록한 객체

    // 1. Spring Security의 핵심 메서드: 사용자 이름으로 DB에서 User 객체를 로드
    @Override
    public User loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("사용자" + username + "를 찾을 수 없습니다."));
    }

    // 2. 회원가입 로직
    @Transactional
    public User registerUser(UserRegisterRequest request) {

        // 중복 사용자 이름 검증
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new IllegalArgumentException("이미 존재하는 사용자 이름입니다.");
        }

        // DTO를 Entity로 변환 및 비밀번호 암호화
        User newUser = new User();
        newUser.setUsername(request.getUsername());

        // 비밀번호를 암호화하여 저장
        String encodedPassword = passwordEncoder.encode(request.getPassword());
        newUser.setPassword(encodedPassword);

        newUser.setEmail(request.getEmail());

        return userRepository.save(newUser);
    }

}
