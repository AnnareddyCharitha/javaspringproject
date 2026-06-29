package org.example.javaspringproject.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class helloname{

    @GetMapping("/helloname")
    public String helloname(){
        return "I Am Charitha";
    }
}
