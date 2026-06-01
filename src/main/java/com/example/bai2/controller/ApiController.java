package com.example.bai2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ApiController {

    // API Public: Đăng ký (Cho phép tất cả)
    @PostMapping("/auth/register")
    public String register() {
        return "Register endpoint: Success!";
    }

    // API Public: Đăng nhập (Cho phép tất cả)
    @PostMapping("/auth/login")
    public String login() {
        return "Login endpoint: Success! (In real app, this returns a JWT)";
    }

    // API Private: Yêu cầu phải xác thực (.authenticated())
    @GetMapping("/users")
    public String getUsers() {
        return "Users list: Only authenticated requests can see this.";
    }

    // API nằm ngoài cụm /api (anyRequest().permitAll() trong cấu hình của bạn)
    @GetMapping("/other-public")
    public String otherPublic() {
        return "This is an external public endpoint.";
    }
}