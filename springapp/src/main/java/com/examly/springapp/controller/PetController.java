package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PetController {

@GetMapping("/api")
public String fetchApi(){
    return "Welcome All";
}

}
