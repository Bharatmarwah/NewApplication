package in.bm.NewsApplication.CONTROLLER;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import in.bm.NewsApplication.MODEL.NewsResponse;
import in.bm.NewsApplication.MODEL.User;
import in.bm.NewsApplication.SERVICE.RedisService;
import in.bm.NewsApplication.SERVICE.newService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/news")
public class NewsController {
    @Autowired
    private newService newService;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private RedisService redisService;



    NewsResponse news = null;

    @GetMapping("/desc")
    public ResponseEntity<?> getDesc(@RequestParam String country) throws JsonProcessingException {

        NewsResponse cached = redisService.get(country);
        if (cached != null) {
            return ResponseEntity.ok("News Description " + cached);
        }
        NewsResponse desc = newService.getDesc(country);
        if (desc != null) {
            redisService.set(country, desc, 500l);
            return ResponseEntity.ok("News Description " + desc);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/title")
    public ResponseEntity<String> getTitle(@RequestParam String country) throws Exception {

        NewsResponse news = newService.getTitle(country);//String java

        ObjectMapper objectMapper = new ObjectMapper();


        String o = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(news);

        System.out.println(o);

        if (news != null) {
            return ResponseEntity.ok("News Titles " + country + " :" + news);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/try")
    public String trying() throws Exception {
        User user = new User(1, "bharat", "bharatmarwah@gmail.com");
        ObjectMapper objectMapper = new ObjectMapper();
        //java object --> json String return
        String jsonString = objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(user);
        return jsonString;
    }

    @GetMapping("/try1")
    public User trying2() throws Exception {
        User user = new User(1, "bharat", "bharatmarwah@gmail.com");
        return user;
    }

    @GetMapping("/cookie")
    public String saveOnCookiee(HttpServletResponse response, HttpServletRequest request) {

        if (request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                cookie.setMaxAge(0);
                response.addCookie(cookie);
            }
        }

        return "deleted cookies";
    }

    @GetMapping("/cookie1")
    public ResponseEntity<String> cookieCreation(HttpServletResponse response) {
        Cookie cookie = new Cookie("name", "BharatMarwah");
        cookie.setMaxAge(60);
        cookie.setPath("/");
        cookie.setSecure(false);
        response.addCookie(cookie);
        return ResponseEntity.ok("ok");
    }

    @GetMapping("session")
    public <T> T getSessionThroughAttribute(HttpServletRequest request) {
        Object jsessionid = request.getHeader("cookie");

        request.setAttribute("1", "Bharat");
        //request.getSession().getId(); best way to get session id
        Object attribute = request.getAttribute("1");
        return (T) attribute;
    }

    @GetMapping("/redis")
    public Object getvalue() {
       Object student = redisTemplate.opsForValue().get("1");
       return student;
    }


}

/*
User logs in → server creates session → JSESSIONID cookie sent.

User is active → session exists → can access protected pages.

User is idle → session expires.

Next request → server sees no session → redirects user to login page.
 */