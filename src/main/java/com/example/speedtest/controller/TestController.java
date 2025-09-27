package com.example.speedtest.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.speedtest.constants.RestAPI;

@RestController
@RequestMapping(value = "/")
public class TestController {

    @GetMapping(value = RestAPI.HELLO)
    public ResponseEntity<String> hello(){
        return ResponseEntity.ok("Hello SpeedTest");
    }

}
