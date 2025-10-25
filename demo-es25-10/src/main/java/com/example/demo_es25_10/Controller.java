package com.example.demo_es25_10;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v3")
public class Controller {

    @GetMapping(path = "/ciao")
    public String ciao(
    ) {
        return "ciao";
    }

}

