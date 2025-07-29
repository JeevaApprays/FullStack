package com.examly.springapp.controller;

import com.examly.springapp.model.Pet;
import com.examly.springapp.service.PetService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/pets")
public class PetController {
    private final PetService service;
    public PetController(PetService s){ this.service = s; }

    @GetMapping public List<Pet> all() { return service.getAllPets(); }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        return service.getPetById(id)
            .<ResponseEntity<?>>map(p -> ResponseEntity.ok(p))
            .orElseGet(() ->
                ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message","Pet with ID "+id+" not found")));
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody Pet pet){
        Pet saved = service.createPet(pet);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
