package com.tejas.dogsapi.service;

import com.tejas.dogsapi.dto.DogRequest;
import com.tejas.dogsapi.dto.DogResponse;
import com.tejas.dogsapi.entity.Dog;
import com.tejas.dogsapi.entity.SubBreed;
import com.tejas.dogsapi.exception.DogNotFoundException;
import com.tejas.dogsapi.exception.DuplicateBreedException;
import com.tejas.dogsapi.mapper.DogMapper;
import com.tejas.dogsapi.repository.DogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class DogService {

    private final DogRepository dogRepository;

    private final DogMapper dogMapper;

    public DogService(
            DogRepository dogRepository,
            DogMapper dogMapper
    ) {

        this.dogRepository = dogRepository;

        this.dogMapper = dogMapper;
    }

    @Transactional(readOnly = true)
    public List<DogResponse> getAllDogs() {

        return dogRepository.findAll()
                .stream()
                .map(dogMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public DogResponse getDogById(Long id) {

        return dogRepository.findById(id)
                .map(dogMapper::toResponse)
                .orElseThrow(
                        () -> new DogNotFoundException(id)
                );
    }

    public DogResponse createDog(DogRequest request) {

        String breed = normalize(request.getBreed());

        if (dogRepository.existsByBreedIgnoreCase(breed)) {

            throw new DuplicateBreedException(breed);
        }

        Dog dog = new Dog();

        dog.setBreed(breed);

        addSubBreeds(
                dog,
                request.getSubBreeds()
        );

        Dog savedDog = dogRepository.save(dog);

        return dogMapper.toResponse(savedDog);
    }

    public DogResponse updateDog(
            Long id,
            DogRequest request
    ) {

        Dog dog = dogRepository.findById(id)
                .orElseThrow(
                        () -> new DogNotFoundException(id)
                );

        String breed = normalize(request.getBreed());

        if (
                dogRepository
                        .existsByBreedIgnoreCaseAndIdNot(
                                breed,
                                id
                        )
        ) {

            throw new DuplicateBreedException(breed);
        }

        dog.setBreed(breed);

        dog.getSubBreeds().clear();

        addSubBreeds(
                dog,
                request.getSubBreeds()
        );

        Dog updatedDog = dogRepository.save(dog);

        return dogMapper.toResponse(updatedDog);
    }

    public void deleteDog(Long id) {

        Dog dog = dogRepository.findById(id)
                .orElseThrow(
                        () -> new DogNotFoundException(id)
                );

        dogRepository.delete(dog);
    }

    private void addSubBreeds(
            Dog dog,
            List<String> subBreedNames
    ) {

        for (String subBreedName : subBreedNames) {

            String normalizedName =
                    normalize(subBreedName);

            if (normalizedName.isBlank()) {
                continue;
            }

            SubBreed subBreed = new SubBreed();

            subBreed.setName(normalizedName);

            dog.addSubBreed(subBreed);
        }
    }

    private String normalize(String value) {

        return value
                .trim()
                .toLowerCase();
    }
}