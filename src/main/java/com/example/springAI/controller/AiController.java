package com.example.springAI.controller;

import com.example.springAI.service.AiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class AiController {
    private final AiService aiService;

    public AiController(AiService aiService){
        this.aiService = aiService;
    }

    @GetMapping("/motivate")
        public Map<String, String> motivate(@RequestParam String topic) {
        String result = aiService.getMotivation(topic);
        return Map.of("response",result);
    }
}

