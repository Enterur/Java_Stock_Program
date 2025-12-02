package kr.or.ddit.stock;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "stock_info") // DB 테이블 이름 지정
@Getter
@Setter
public class Stock {
    // 종목 코드는 PK이며, 데이터의 고유 식별자의 역할
    @Id
    @Column(length = 10, nullable = false)
    private String ticker; // 종목코드
    
    @Column(nullable = false)
    private String name; // 종목명
    
    private String market; // 시장 구분

    // 필요시 Industry, Sector등 정보 추가 가능
}
