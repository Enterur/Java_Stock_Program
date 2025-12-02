package kr.or.ddit.data;

import kr.or.ddit.stock.Stock;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDate;

@Entity
@Table(name = "daily_price")
@Getter
@Setter
public class DailyPrice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // 내부적으로 사용한 PK

    // ManyToOne 관계: 여러 DailyPrice가 하나의 Stock에 연결됨
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ticker", nullable = false)
    private Stock stock;

    @Column(nullable = false)
    private LocalDate tradeDate; // 거래 날짜(yyyy-mm-dd)

    private Double open; // 시가
    private Double high; // 고가
    private Double low; // 저가
    
    @Column(nullable = false)
    private Double close; // 종가
    
    private Long volume; // 거래량

    /* 복합 유니크 제약 조건: 하나의 종목(ticker)에 같은 날짜(tradeDate) 데이터는 하나만 존재해야 함
    실제 DB 스키마 생성 시 @Table(uniqueConstraints = {@UniqueConstraint(columnNames = {"ticker", "tradeDate"})}) 추가 필요 */
}
