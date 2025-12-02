package kr.or.ddit.stock;

import kr.or.ddit.user.User;
import kr.or.ddit.user.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TradeService {
    private final UserRepository userRepository; // User 객체의 잔고를 수정하기 위해 필요
    private final StockRepository stockRepository;

    // TODO: DailyPrice, TradeHistory, Repository도 필요
    @Transactional // DB transaction 보장(잔고 처리 중 오류나면 롤백)
    public void buyStock(String username, TradeRequest request) {

        // 1. user 잔고 확인
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new IllegalArgumentException("사용자를 찾을 수 없습니다."));

        // 2. 종목 확인
        stockRepository.findByTicker(request.getTicker())
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 종목 코드입니다."));

        // 3. 거래 금액 계산
        double totalCost = request.getPrice() * request.getQuantity();

        // 4. 잔고 확인 및 매수 처리
        if (user.getBalance() < totalCost) {
            throw new IllegalArgumentException("잔고가 부족합니다. (현재 잔고: " + user.getBalance() + ")");
        }

        // 5. DB 업데이트
        user.setBalance(user.getBalance() - totalCost);
        // TODO: 매매기록 (TradeHistory) 저장 로직 추가

        userRepository.save(user);
        // 실제 보유 주식 수량 관리 로직은 이 코드가 완료된 후 추가
    }
    // TODO: public void sellStock() 메서드 추가 필요 시
}
