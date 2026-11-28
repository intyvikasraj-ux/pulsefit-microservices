package com.klu.springmvc;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FallbackController {

    @GetMapping("/fallback/ms1")
    public String fallbackms1() {
        return "MS1 Member Service is down. Please try again later";
    }

    @GetMapping("/fallback/ms2")
    public String fallbackms2() {
        return "MS2 Subscription Service is down. Please try again later";
    }

    @GetMapping("/fallback/ms3")
    public String fallbackms3() {
        return "MS3 Attendance Service is down. Please try again later";
    }
}