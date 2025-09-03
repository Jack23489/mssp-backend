package com.scu.mssp.service2.controller;

import com.scu.mssp.service2.feign.Service1Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Test2Controller {

    @Autowired
    private Service1Client service1Client;

    @GetMapping ("/test2")
    public String test() {
        return service1Client.test1();
    }
}
