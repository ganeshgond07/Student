package com.git.project.Student.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/home")
    public String studentHello(){
        return "Hello I am Student";
    }

}
