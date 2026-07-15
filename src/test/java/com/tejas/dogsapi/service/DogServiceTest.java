package com.tejas.dogsapi.service;

import com.tejas.dogsapi.dto.DogRequest;
import com.tejas.dogsapi.dto.DogResponse;
import com.tejas.dogsapi.entity.Dog;
import com.tejas.dogsapi.exception.DogNotFoundException;
import com.tejas.dogsapi.exception.DuplicateBreedException;
import com.tejas.dogsapi.mapper.DogMapper;
import com.tejas.dogsapi.repository.DogRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class DogServiceTest {

    @Mock
    private DogRepository dogRepository;

    @Mock
    private DogMapper dogMapper;

    @InjectMocks
    private DogService dogService;

    private Dog dog;

    private DogResponse dogResponse;

    @BeforeEach
    void setUp() {

        dog = new Dog();
        dog.setId(1L);
        dog.setBreed("labrador");

        dogResponse = new DogResponse();
        dogResponse.setId(1L);
        dogResponse.setBreed("labrador");
        dogResponse.setSubBreeds(List.of());
    }

    @Test
    void getAllDogs_shouldReturnAllDogs() {

        when(dogRepository.findAll())
                .thenReturn(List.of(dog));

        when(dogMapper.toResponse(dog))
                .thenReturn(dogResponse);

        List<DogResponse> result =
                dogService.getAllDogs();

        assertEquals(1, result.size());

        assertEquals(
                "labrador",
                result.getFirst().getBreed()
        );

        verify(dogRepository).findAll();

        verify(dogMapper).toResponse(dog);
    }

    @Test
    void getDogById_shouldReturnDog() {

        when(dogRepository.findById(1L))
                .thenReturn(Optional.of(dog));

        when(dogMapper.toResponse(dog))
                .thenReturn(dogResponse);

        DogResponse result =
                dogService.getDogById(1L);

        assertEquals(1L, result.getId());

        assertEquals(
                "labrador",
                result.getBreed()
        );

        verify(dogRepository).findById(1L);

        verify(dogMapper).toResponse(dog);
    }

    @Test
    void getDogById_shouldThrowWhenDogNotFound() {

        when(dogRepository.findById(999L))
                .thenReturn(Optional.empty());

        DogNotFoundException exception =
                assertThrows(
                        DogNotFoundException.class,
                        () -> dogService.getDogById(999L)
                );

        assertEquals(
                "Dog not found with id: 999",
                exception.getMessage()
        );

        verify(dogRepository).findById(999L);

        verify(
                dogMapper,
                never()
        ).toResponse(any(Dog.class));
    }

    @Test
    void createDog_shouldCreateDog() {

        DogRequest request = new DogRequest();

        request.setBreed(" Goldendoodle ");

        request.setSubBreeds(
                List.of(
                        " Miniature ",
                        " Standard "
                )
        );

        DogResponse createdResponse =
                new DogResponse();

        createdResponse.setId(2L);

        createdResponse.setBreed(
                "goldendoodle"
        );

        createdResponse.setSubBreeds(
                List.of(
                        "miniature",
                        "standard"
                )
        );

        when(
                dogRepository
                        .existsByBreedIgnoreCase(
                                "goldendoodle"
                        )
        ).thenReturn(false);

        when(dogRepository.save(any(Dog.class)))
                .thenAnswer(
                        invocation ->
                                invocation.getArgument(0)
                );

        when(
                dogMapper.toResponse(
                        any(Dog.class)
                )
        ).thenReturn(createdResponse);

        DogResponse result =
                dogService.createDog(request);

        assertEquals(
                "goldendoodle",
                result.getBreed()
        );

        assertEquals(
                2,
                result.getSubBreeds().size()
        );

        assertTrue(
                result.getSubBreeds()
                        .contains("miniature")
        );

        assertTrue(
                result.getSubBreeds()
                        .contains("standard")
        );

        verify(
                dogRepository
        ).existsByBreedIgnoreCase(
                "goldendoodle"
        );

        verify(
                dogRepository
        ).save(any(Dog.class));
    }

    @Test
    void createDog_shouldThrowWhenBreedAlreadyExists() {

        DogRequest request = new DogRequest();

        request.setBreed("Labrador");

        request.setSubBreeds(List.of());

        when(
                dogRepository
                        .existsByBreedIgnoreCase(
                                "labrador"
                        )
        ).thenReturn(true);

        DuplicateBreedException exception =
                assertThrows(
                        DuplicateBreedException.class,
                        () -> dogService.createDog(request)
                );

        assertEquals(
                "Dog breed already exists: labrador",
                exception.getMessage()
        );

        verify(
                dogRepository
        ).existsByBreedIgnoreCase(
                "labrador"
        );

        verify(
                dogRepository,
                never()
        ).save(any(Dog.class));
    }

    @Test
    void updateDog_shouldUpdateDog() {

        DogRequest request = new DogRequest();

        request.setBreed("Labrador");

        request.setSubBreeds(
                List.of("American")
        );

        DogResponse updatedResponse =
                new DogResponse();

        updatedResponse.setId(1L);

        updatedResponse.setBreed("labrador");

        updatedResponse.setSubBreeds(
                List.of("american")
        );

        when(dogRepository.findById(1L))
                .thenReturn(Optional.of(dog));

        when(
                dogRepository
                        .existsByBreedIgnoreCaseAndIdNot(
                                "labrador",
                                1L
                        )
        ).thenReturn(false);

        when(dogRepository.save(dog))
                .thenReturn(dog);

        when(dogMapper.toResponse(dog))
                .thenReturn(updatedResponse);

        DogResponse result =
                dogService.updateDog(
                        1L,
                        request
                );

        assertEquals(
                "labrador",
                result.getBreed()
        );

        assertEquals(
                List.of("american"),
                result.getSubBreeds()
        );

        verify(dogRepository).findById(1L);

        verify(dogRepository).save(dog);
    }

    @Test
    void updateDog_shouldThrowWhenDogNotFound() {

        DogRequest request = new DogRequest();

        request.setBreed("Labrador");

        request.setSubBreeds(List.of());

        when(dogRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                DogNotFoundException.class,
                () -> dogService.updateDog(
                        999L,
                        request
                )
        );

        verify(dogRepository).findById(999L);

        verify(
                dogRepository,
                never()
        ).save(any(Dog.class));
    }

    @Test
    void deleteDog_shouldDeleteDog() {

        when(dogRepository.findById(1L))
                .thenReturn(Optional.of(dog));

        dogService.deleteDog(1L);

        verify(dogRepository).findById(1L);

        verify(dogRepository).delete(dog);
    }

    @Test
    void deleteDog_shouldThrowWhenDogNotFound() {

        when(dogRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                DogNotFoundException.class,
                () -> dogService.deleteDog(999L)
        );

        verify(dogRepository).findById(999L);

        verify(
                dogRepository,
                never()
        ).delete(any(Dog.class));
    }
}