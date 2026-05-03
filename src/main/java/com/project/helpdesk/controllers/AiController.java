package com.project.helpdesk.controllers;

import com.project.helpdesk.services.AIService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/v1/helpdesk")
@RequiredArgsConstructor
public class AiController {

    private final AIService service;

    @PostMapping
    public ResponseEntity<String> getResponse(@RequestBody String query, @RequestHeader("conversationId") String conversationId){
        return ResponseEntity.ok(service.getResponseFromAssistant(query,conversationId));
    }

    @PostMapping("/stream")
    public Flux<String> streamResponse(@RequestBody String query, @RequestHeader("conversationId") String conversationId){
        return service.streamResponseFromAssistant(query,conversationId);
    }
}
