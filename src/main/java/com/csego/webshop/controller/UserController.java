package com.csego.webshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    @GetMapping("/user")
    public String userPage(Model model) {
        // Itt adj hozzá user-specifikus attribútumokat, ha szükséges.
        return "user"; // templates/user.html
    }
}

