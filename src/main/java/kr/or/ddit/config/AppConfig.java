package kr.or.ddit.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AppConfig {
    @Bean // 스프링 컨테이너에 RestTemplate 객체를 등록
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}