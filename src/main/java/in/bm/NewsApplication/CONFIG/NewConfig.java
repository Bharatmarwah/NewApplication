package in.bm.NewsApplication.CONFIG;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;


@Configuration
public class NewConfig {

    @Bean
    public RestTemplate restTemplate(){
        return new RestTemplate();// used for fetching external api
        //a Java HTTP client inside your Spring Boot app that talks to other servers and gets JSON
    }
}
