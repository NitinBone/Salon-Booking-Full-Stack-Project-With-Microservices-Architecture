package com.nb.controller;

import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    public String HomeControllerHandler() {
        return "salon microservices for salon booking";
    }
}
