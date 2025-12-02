package kr.or.ddit.stock;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TradeRequest {
    @NotBlank(message = "종목 코드는 필수입니다.")
    private String ticker;

    @NotNull(message = "수량은 필수입니다.")
    @Min(value = 1, message = "수량은 최소 1주 이상이어야 힙니다.")
    private Integer quantity;

    @NotNull(message = "주문 가격은 필수입니다.")
    @Min(value = 1, message = "가격은 1원 이상이어야 합니다.")
    private Integer price; // 주문 가격

    // 매수/매도를 구분하는 필드는 TradeController에서 경로를 통해 구분 가능
}