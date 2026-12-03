package com.springbootfundamentals.project1;


import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Start {

    @RequestMapping("/")
    public String great(){
        return "Jai baba Ki, baba bhali rakhiye ";
    }


}

