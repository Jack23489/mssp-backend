package com.scu.mssp.gateway.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author FXL
 * @version 1.0
 * @date 2025/9/3-22:43
 * @description
 */

@RestController
public class GatewayController {

    @GetMapping ("/hello")
    public String hello() {
        return "hello world";
    }

}
