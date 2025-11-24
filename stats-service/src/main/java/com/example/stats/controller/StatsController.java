package com.example.stats.controller;

import com.example.stats.dto.SummaryRequest;
import com.example.stats.dto.SummaryResponse;
import com.example.stats.service.StatsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/")
public class StatsController {

    private final StatsService statsService;

    public StatsController(StatsService statsService) {
        this.statsService = statsService;
    }

    @GetMapping("health")
    public ResponseEntity<?> health() {
        return ResponseEntity.ok().body("{\"status\":\"OK\"}");
    }

    @PostMapping("summary")
    public ResponseEntity<?> summary(@RequestBody SummaryRequest request) {
        try {
            SummaryResponse response = statsService.summarize(request.getValues());
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }
}
