package in.bm.NewsApplication.SERVICE;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import in.bm.NewsApplication.MODEL.NewsResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class newService {

    @Autowired
    private RestTemplate restTemplate;

    // https://newsapi.org/v2/everything?q=delhi&from=FROMDATE&sortBy=publishedAt&=91983520d34746d38d5e9acf7dd5df7c"

    private static final String apiKey = "91983520d34746d38d5e9acf7dd5df7c";
    private static final String api =
            "https://newsapi.org/v2/everything?q=CITY&from=FROMDATE&sortBy=publishedAt&apiKey=APIKEY";

    // Helper method to build final API with dynamic date
    private String buildApiUrl(String country) {
        String todayMinus30 = LocalDate.now()
                .minusDays(29) // within free-plan limit
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        return api.replace("CITY", country)
                .replace("FROMDATE", todayMinus30)
                .replace("APIKEY", apiKey);
    }

    public NewsResponse getDesc(String country) throws JsonProcessingException {
        String finalApi = buildApiUrl(country);

        ResponseEntity<String> response = restTemplate.exchange(
                finalApi, HttpMethod.GET, null, String.class);

        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode node = objectMapper.readTree(response.getBody());

        List<String> descriptions = new ArrayList<>();
        for (JsonNode article : node.get("articles")) {
            descriptions.add(article.get("description").asText());
        }

        NewsResponse newsResponse = new NewsResponse();
        newsResponse.setDescription(descriptions);
        System.out.println(newsResponse);
        return newsResponse;
    }

    public NewsResponse getTitle(String country) throws JsonProcessingException {
        String finalApi = buildApiUrl(country);

        ResponseEntity<String> response = restTemplate.exchange(
                finalApi, HttpMethod.GET, null, String.class);

        ObjectMapper objectMapper = new ObjectMapper();
        JsonNode node = objectMapper.readTree(response.getBody());

        List<String> titles = new ArrayList<>();
        for (JsonNode article : node.get("articles")) {
            titles.add(article.get("title").asText());
        }

        NewsResponse newsResponse = new NewsResponse();
        newsResponse.setTitle(titles);
        return newsResponse;
    }
}
