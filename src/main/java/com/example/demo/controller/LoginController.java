package com.example.demo.controller;
import com.example.demo.service.AdminService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoginController {
    @Autowired
    private AdminService adminService;
    @GetMapping("/login")
    public String loginPage() {

        return "login";
    }

    @PostMapping("/login")
    public String login(String username, String password, HttpSession session) {
        if (adminService.verify(username, password)) {
            session.setAttribute("user", username);
            System.out.println("=======已登录=======");
            return "redirect:/view";
        }
        else {
            return "redirect:/login?error=true";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        System.out.println("=======已退出=======");
        return "redirect:/login";
    }


}
