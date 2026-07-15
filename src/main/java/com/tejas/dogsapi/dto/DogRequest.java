package com.tejas.dogsapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class DogRequest {

    @NotBlank(message = "Breed name is required")
    private String breed;

    @NotNull(message = "Sub-breeds list cannot be null")
    private List<String> subBreeds;

    public String getBreed() {
        return breed;
    }

    public void setBreed(String breed) {
        this.breed = breed;
    }

    public List<String> getSubBreeds() {
        return subBreeds;
    }

    public void setSubBreeds(List<String> subBreeds) {
        this.subBreeds = subBreeds;
    }
}