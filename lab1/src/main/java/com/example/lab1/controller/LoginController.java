package com.example.lab1.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class LoginController {

    @RequestMapping("/login/{action}")
    public String login(Model model, @PathVariable("action") String action) {
        switch (action) {
            case "form" -> model.addAttribute("message", "Vui lòng đăng nhập"); // [cite: 190]
            case "success" -> model.addAttribute("message", "Đăng nhập thành công"); // [cite: 191]
            case "failure" -> model.addAttribute("message", "Sai thông tin đăng nhập"); // [cite: 192]
            case "exit" -> model.addAttribute("message", "Đăng xuất thành công"); // [cite: 193]
        }
        return "login"; // [cite: 207]
    }
}