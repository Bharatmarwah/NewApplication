package in.bm.NewsApplication.MODEL;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data

public class NewsResponse {
    private List<String> description;
    private List<String> title;

}

