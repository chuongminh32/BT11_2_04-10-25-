package vn.iotstar.restcontroller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // yêu cầu đăng nhập (bị chặn -> chuyển về /login)
    @GetMapping("/hello")
    public String hello(Authentication auth) {
        String user = auth != null ? auth.getName() : "Guest";
        return "hello is " + user;
    }
}
