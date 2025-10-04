package vn.iotstar.restcontroller;

import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;
import vn.iotstar.entity.UserInfo;
import vn.iotstar.service.UserService;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // POST http://localhost:8080/user/new
    @PostMapping("/new")
    public String addUser(@RequestBody UserInfo userInfo) {
        return userService.addUser(userInfo);
    }
}
