package com.csego.webshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @GetMapping("/")
    public String home() {
        return "home"; // Visszaadja a home.html sablont
    }

    @GetMapping("/login")
    public String login() {
        return "login"; // Spring Security automatikusan kezeli a bejelentkezést
    }

    @GetMapping("/logout")
    public String logout() {
        return "redirect:/"; // Kijelentkezés után visszairányít a kezdőoldalra
    }
}
