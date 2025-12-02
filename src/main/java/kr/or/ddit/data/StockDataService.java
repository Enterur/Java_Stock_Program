package kr.or.ddit.data;

import kr.or.ddit.stock.Stock;
import kr.or.ddit.stock.StockRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class StockDataService {
    private final DailyPriceRepository dailyPriceRepository;
    private final StockRepository stockRepository;
    private final RestTemplate restTemplate; // API 호출을 위해 필요 (Bean 등록 필요)
    private final Random random =  new Random();

    // 1. 외부 API 호출 및 DB 저장 로직
    @Transactional
    public void fetchAndSavePrices(String ticker, LocalDate startDate, LocalDate endDate) {
        // 1. 종목 확인
        Stock stock = stockRepository.findByTicker(ticker)
                .orElseThrow(() -> new IllegalArgumentException("존재하지 않는 종목입니다."));

        // 2. 외부 API 호출
        // String apiUrl = "https://apiportal.koreainvestment.com/openapi/...")
        // String apiResponse = restTemplate.getForObject(apiUrl, String.class);

        // TODO: 실제 API 응답(JSON)을 파싱하여 List<DailyPrice> 객체로 변환하는 복잡한 로직 구현

        // 3. 임시 데이터 생성 (API 연동 전 테스트용)
        //List<DailyPrice> fetchedPrices = createDummyData(stock, startDate, endDate);

        // 4. DB에 저장
        // dailyPriceRepository.saveAll(fetchedPrices);
    }

    // 2. 그래프 추종을 위한 데이터 조회 및 가공
    public List<DailyPrice> getChartData(String ticker, LocalDate startDate, LocalDate endDate boolean applyNoise) {
        // 1. DB에서 조회
        List<DailyPrice> data = dailyPriceRepository.findByStock_TickerAndTradeDateBetweenOrderByTradeDateAsc(
                ticker, startDate, endDate
        );

        // 2. 주가에 랜덤 값 적용 (random 값 지정 로직)
        /* if (applyNoise) {
            data = applyRandomNoise(data);
        } */

        return data;
    }

    // 3. 랜덤 값 지정 로직
    private List<DailyPrice> applyRandomNoise(List<DailyPrice> data) {
        // 실제 API에서 가져온 주가 데이터에 작은 랜덤 노이즈를 적용하여 시뮬레이션 효과 부여

        for (DailyPrice dailyPrice : data) {
            // -0.0. ~ +0.01 사이의 변화율 (noise: 0.01%)
            double noiseFactor = 1 + (random.nextDouble() - 0.5) * 0.0002;

            double originalClose = price.getClose();
            price.setClose(originalClose * noiseFactor);
            // 시가, 고가, 저가에도 noise 적용 가능
        }

        return data;
    }

    // Todo: createDummyData() 메서드 등은 생략
}