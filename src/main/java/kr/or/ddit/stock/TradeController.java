package kr.or.ddit.stock;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/trade")
@RequiredArgsConstructor
public class TradeController {
    private final TradeService tradeService;

    // POST /api/trade/buy: 주식 매수 요청
    @PostMapping("/buy")
    public ResponseEntity<String> buy(@RequestBody @Valid TradeRequest request, Authentication authentication) {
        // Spring Security를 통해 인증된 username을 가져오기
        String username = authentication.getName();

        try {
            tradeService.buyStock(username, request);
            return ResponseEntity.ok(request.getTicker() + " 종목 " + request.getQuantity() + "주 매수 성공!");

        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            return new ResponseEntity<>("서버 오류가 발생했습니다.", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // TODO: POST /api/trade/sell: 주식 매도 요청 로직 추가
}