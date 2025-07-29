package com.examly.springapp.controller;

import com.examly.springapp.model.AdoptionRequest;
import com.examly.springapp.service.AdoptionRequestService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/adoption-requests")
public class AdoptionRequestController {
    private final AdoptionRequestService service;
    public AdoptionRequestController(AdoptionRequestService s){ this.service = s; }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody AdoptionRequest req){
        AdoptionRequest saved = service.createAdoptionRequest(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping public List<AdoptionRequest> all() {
        return service.getAllAdoptionRequests();
    }
}
