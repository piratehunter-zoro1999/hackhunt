package com.hackhunt.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class TestController {

    @GetMapping("/hello/{name}")
    public String test(@PathVariable String name){

        return ("Hello, " + name + "!");
    }

    @GetMapping("/challenge")
    public Map<String,String> search(@RequestParam String difficulty){

        Map<String,String> response = new HashMap<>();
        response.put("message","fetching challenges");

        if("easy".equalsIgnoreCase(difficulty)){
            response.put("difficulty","Easy");
        }
        else if("medium".equalsIgnoreCase(difficulty) ){
            response.put("difficulty","Medium");
        }
        else if("hard".equalsIgnoreCase(difficulty) ){
            response.put("difficulty","Hard");
        }
        else{
            throw new IllegalArgumentException(
                    "Invalid difficulty: " + difficulty
            );
        }

        return response;
    }
}
