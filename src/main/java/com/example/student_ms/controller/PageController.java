package com.example.student_ms.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "index.html"; // static/index.html
    }

    @GetMapping("/add")
    public String addStudentPage() {
        return "add.html"; // static/add.html
    }

    @GetMapping("/edit/{id}")
    public String editStudentPage() {
        return "edit.html"; // static/edit.html
    }
}
