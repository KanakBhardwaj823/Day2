package com.example.day2;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@Controller
public class Home {
    @GetMapping("/")
    public String hello() {
        return "index";  // index.html
    }

    @GetMapping("/about")
    public String about() {
        return "about";  // about.html
    }

    @GetMapping("/info")
    public String info() {
        return "info";   // info.html
    }
}
