package com.demo.ss9_b4.controller;

import com.demo.ss9_b4.model.ShopDTO;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;

import java.util.Scanner;

@Controller
@SessionAttributes("shopData")
public class ShopController {
    @ModelAttribute("shopData")
    public ShopDTO createForm() {
        return new ShopDTO();
    }

    @PostMapping("/step1")
    public String step1(@ModelAttribute("shopData") ShopDTO dto) {
        return "step2-page";
    }

    @PostMapping("/step2")
    public String step2(@ModelAttribute("shopData") ShopDTO dto) {
        return "step3-page";
    }

    @PostMapping("/step3")
    public String finish(@ModelAttribute("shopData") ShopDTO dto, SessionStatus status) {
        System.out.println("Đã lưu gian hàng: " + dto.getShopName());
        status.setComplete();
        return "redirect:/success";
    }
}
