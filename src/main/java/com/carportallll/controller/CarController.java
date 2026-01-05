package com.carportallll.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/car")
public class CarController {

    //url- http://localhost:8080/api/v1/car
    //the toke is coming(submitting) via this url through postman//along with the token the header information(authorization(key)(consist token(value)) n other things coming) coming via the url
    // need to extract the toke from the url
    @GetMapping
    public String getMessage(){
        return "hello";
    }
}
