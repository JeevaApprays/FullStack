// springapp/src/main/java/com/examly/springapp/controller/AdoptionRequestController.java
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
    private final AdoptionRequestService svc;
    public AdoptionRequestController(AdoptionRequestService svc){ this.svc = svc; }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody AdoptionRequest req){
        AdoptionRequest created = svc.createAdoptionRequest(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public List<AdoptionRequest> getAll(){
        return svc.getAllAdoptionRequests();
    }
}
