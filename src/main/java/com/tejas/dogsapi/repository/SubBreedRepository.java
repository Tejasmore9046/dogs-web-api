package com.tejas.dogsapi.repository;

import com.tejas.dogsapi.entity.SubBreed;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubBreedRepository
        extends JpaRepository<SubBreed, Long> {
}