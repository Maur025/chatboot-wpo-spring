package com.kernotec.chatbootwp.rest.controller;

import com.kernotec.chatbootwp.rest.ApiSpec.ChatbotModelTestSpec;
import com.kernotec.chatbootwp.service.ChatbotService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping(path = ChatbotModelTestSpec.BASE_PATH)
@RequiredArgsConstructor
@RestController
@Profile({"dev"})
public class ChatbotModelTestController {

    private final ChatbotService chatbotService;

    @PostMapping
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<String> chatTest(@RequestBody String query) {

        return ResponseEntity.ok(chatbotService.chat(query, "test-identifier"));
    }
}
