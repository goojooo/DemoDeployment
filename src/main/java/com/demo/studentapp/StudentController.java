package com.demo.studentapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentRepository repo;

    // Show homepage with all students
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("students", repo.findAll());
        model.addAttribute("student", new Student());
        return "index";
    }

    // Save new student from form
    @PostMapping("/save")
    public String save(@ModelAttribute Student student) {
        repo.save(student);
        return "redirect:/";
    }
}