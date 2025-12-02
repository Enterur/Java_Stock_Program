package kr.or.ddit.data;

import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface DailyPriceRepository extends JpaRepository<DailyPrice, Long> {
    /*
    * 특정 종목 코드와 기간(시작일 ~ 종료일) 사이의 일별 주가를 조회
    * 그래프 추종 기능의 핵심 조회 메서드
    */
    List<DailyPrice> findByStock_TickerAndTradeDateBetweenOrderByTradeDateAsc(
            String ticker,
            LocalDate tradeDate,
            LocalDate endDate
    );

    // 특정 종목의 가장 최근 날짜 데이터를 조회하는 메서드 (업데이트 로직에 필요)
    List<DailyPrice> findTop1ByStock_TickerOrderByTradeDateDesc(String ticker);
}