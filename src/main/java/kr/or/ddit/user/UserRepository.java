package kr.or.ddit.user;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// JpaRepository<[entity class], [PK type]>
public interface UserRepository extends JpaRepository<User, Long> {
    // Spring Data JPA의 쿼리 메서드: username으로 User 객체를 찾음
    // 로그인 및 회원가입 시 중복 검사에 사용됨
    Optional<User> findByUsername(String username);
}