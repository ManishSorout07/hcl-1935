package com.springbootfundamentals.project1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Employeecontroller {
    
    @GetMapping("/home")
    public String welcome(){
        return "<h2 style='color:red'> Jai Baba Ki </h2>";
    }
}
