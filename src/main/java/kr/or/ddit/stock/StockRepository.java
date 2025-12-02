package kr.or.ddit.stock;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

// JpaRepository<[엔티티 클래스], [PK 타입 (여기서는 String)]>
public interface StockRepository extends JpaRepository<Stock, String> {
    // 종목 코드로 Stock 객체를 찾는 메서드를 정의
    Optional<Stock> findByTicker(String ticker);
}