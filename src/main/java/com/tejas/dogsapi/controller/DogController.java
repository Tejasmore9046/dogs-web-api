package com.tejas.dogsapi.controller;

import com.tejas.dogsapi.dto.DogRequest;
import com.tejas.dogsapi.dto.DogResponse;
import com.tejas.dogsapi.service.DogService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/dogs")
@Tag(
        name = "Dogs",
        description = "CRUD operations for dog breeds and sub-breeds"
)
public class DogController {

    private final DogService dogService;

    public DogController(DogService dogService) {
        this.dogService = dogService;
    }

    @Operation(
            summary = "Get all dog breeds",
            description = "Returns all dog breeds and their sub-breeds"
    )
    @GetMapping
    public ResponseEntity<List<DogResponse>> getAllDogs() {

        return ResponseEntity.ok(
                dogService.getAllDogs()
        );
    }

    @Operation(
            summary = "Get a dog breed by ID",
            description = "Returns a dog breed and its sub-breeds using the dog ID"
    )
    @GetMapping("/{id}")
    public ResponseEntity<DogResponse> getDogById(
            @PathVariable Long id
    ) {

        return ResponseEntity.ok(
                dogService.getDogById(id)
        );
    }

    @Operation(
            summary = "Create a dog breed",
            description = "Creates a new dog breed with its sub-breeds"
    )
    @PostMapping
    public ResponseEntity<DogResponse> createDog(
            @Valid @RequestBody DogRequest request
    ) {

        DogResponse response =
                dogService.createDog(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @Operation(
            summary = "Update a dog breed",
            description = "Updates an existing dog breed and replaces its sub-breeds"
    )
    @PutMapping("/{id}")
    public ResponseEntity<DogResponse> updateDog(
            @PathVariable Long id,
            @Valid @RequestBody DogRequest request
    ) {

        return ResponseEntity.ok(
                dogService.updateDog(id, request)
        );
    }

    @Operation(
            summary = "Delete a dog breed",
            description = "Deletes a dog breed and its associated sub-breeds"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDog(
            @PathVariable Long id
    ) {

        dogService.deleteDog(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}