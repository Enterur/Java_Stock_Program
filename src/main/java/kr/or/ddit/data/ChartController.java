package kr.or.ddit.data;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/data")
@RequiredArgsConstructor
public class ChartController {
    private final StockDataService stockDataService;

    @GetMapping("/chart")
    public ResponseEntity<List<DailyPrice>> getChartData(
            @RequestParam String ticker,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start, // 날짜 형식 자동 변환
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end,
            @RequestParam(defaultValue = "false") boolean noise
    ) {
        // Service를 호출하여 필터링된 데이터와 랜덤 노이즈가 적용된 데이터를 받아오기
        List<DailyPrice> chartData = stockDataService.getChartData(ticker, start, end, noise);

        if (chartData.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(chartData);
    }
}