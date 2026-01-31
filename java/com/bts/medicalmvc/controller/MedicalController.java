package com.bts.medicalmvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MedicalController {

    @GetMapping("/patient")
    public String patient() {
        return "patient";
    }

    @GetMapping("/appointment")
    public String appointment() {
        return "appointment";
    }

    @GetMapping("/payment")
    public String payment() {
        return "payment";
    }

    @GetMapping("/doctor")
    public String doctor() {
        return "doctor";
    }
}
