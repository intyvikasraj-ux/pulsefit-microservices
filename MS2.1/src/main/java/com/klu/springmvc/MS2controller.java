package com.klu.springmvc;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ms2")
public class MS2controller {

    @GetMapping("/mul")
    public String add(@RequestParam("a") int a,
                      @RequestParam("b") int b) {

        int Result = a * b;
        return "MS2.1-Multiplication=" + Result;
    }
}