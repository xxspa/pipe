package com.newzhxu.pipe;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
@RequestMapping
public class PipeApplication {

    public static void main(String[] args) {
        SpringApplication.run(PipeApplication.class, args);
    }
    @GetMapping
    public String hello() {
        return "Hello World 1";
    }


}
