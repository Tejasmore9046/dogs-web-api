package com.tejas.dogsapi.mapper;

import com.tejas.dogsapi.dto.DogResponse;
import com.tejas.dogsapi.entity.Dog;
import com.tejas.dogsapi.entity.SubBreed;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DogMapper {

    public DogResponse toResponse(Dog dog) {

        DogResponse response = new DogResponse();

        response.setId(dog.getId());

        response.setBreed(dog.getBreed());

        List<String> subBreeds = dog.getSubBreeds()
                .stream()
                .map(SubBreed::getName)
                .toList();

        response.setSubBreeds(subBreeds);

        response.setCreatedAt(dog.getCreatedAt());

        response.setUpdatedAt(dog.getUpdatedAt());

        return response;
    }
}