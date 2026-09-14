package com.kernotec.chatbootwp.rest.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(path = "/")
public class WebhookContentController {

    @GetMapping("privacy-policy")
    public String privacyPolicy() {
        return "forward:/index.html";
    }
}
