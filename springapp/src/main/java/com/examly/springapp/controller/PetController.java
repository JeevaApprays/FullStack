// springapp/src/main/java/com/examly/springapp/controller/PetController.java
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
    private final PetService svc;
    public PetController(PetService svc){ this.svc = svc; }

    @GetMapping
    public List<Pet> getAll(){ return svc.getAllPets(); }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        return svc.getPetById(id)
            .<ResponseEntity<?>>map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("message", "Pet with ID " + id + " not found")));
    }

    @PostMapping
    public ResponseEntity<Pet> create(@Valid @RequestBody Pet pet){
        Pet saved = svc.createPet(pet);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
}
