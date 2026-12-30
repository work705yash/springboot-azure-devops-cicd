package com.base.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class HelloController {
	@GetMapping("/hello")
    public String hello() {
        return "Hello World! CI/CD is coming.";
    }

}
