package com.example.aihelpdesk.conroller;

import com.example.aihelpdesk.service.AiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/ai")
@RequiredArgsConstructor
public class AiController {

    private final AiService aiService;

    @PostMapping
    public ResponseEntity<String> getResponse(@RequestBody String query, @RequestParam String sessionId){
        return ResponseEntity.status(200).body(aiService.getResponse(query,sessionId));
    }
}
