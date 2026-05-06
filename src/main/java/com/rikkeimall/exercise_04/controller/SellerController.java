package com.rikkeimall.exercise_04.controller;

import com.rikkeimall.exercise_04.dto.SellerDto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;

@Controller
@RequestMapping("/register")
@SessionAttributes("seller")
public class SellerController {

    @GetMapping({"", "/step1"})
    public String step1() {
        return "register/step1";
    }

    @ModelAttribute("seller")
    public SellerDto initSeller() {
        return new SellerDto();
    }

    @PostMapping("/step1")
    public String handleStep1(@ModelAttribute("seller") SellerDto seller) {
        return "redirect:/register/step2";
    }

    @GetMapping("/step2")
    public String step2() {
        return "register/step2";
    }

    @PostMapping("/step2")
    public String handleStep2(@ModelAttribute("seller") SellerDto seller) {
        return "redirect:/register/step3";
    }

    @GetMapping("/step3")
    public String step3(@ModelAttribute("seller") SellerDto seller) {
        return "register/step3";
    }

    @PostMapping("/complete")
    public String complete(@ModelAttribute("seller") SellerDto seller,
                           SessionStatus status) {

        System.out.println("Saving: " + seller.getFullName());

        status.setComplete();

        return "register/success";
    }
}
