package com.tejas.dogsapi.repository;

import com.tejas.dogsapi.entity.Dog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DogRepository
        extends JpaRepository<Dog, Long> {

    boolean existsByBreedIgnoreCase(String breed);

    boolean existsByBreedIgnoreCaseAndIdNot(
            String breed,
            Long id
    );
}