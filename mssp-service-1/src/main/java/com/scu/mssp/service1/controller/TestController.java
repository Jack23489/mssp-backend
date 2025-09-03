package com.scu.mssp.service1.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @Value ("${com.info:world}")
    private String info;

    @GetMapping ("/test1")
    public String test() {
        System.out.println(info);
        return info;
    }
}
