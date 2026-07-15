package com.tejas.dogsapi.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tejas.dogsapi.dto.DogRequest;
import com.tejas.dogsapi.dto.DogResponse;
import com.tejas.dogsapi.exception.DogNotFoundException;
import com.tejas.dogsapi.exception.DuplicateBreedException;
import com.tejas.dogsapi.exception.GlobalExceptionHandler;
import com.tejas.dogsapi.service.DogService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDateTime;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class DogControllerTest {

    @Mock
    private DogService dogService;

    private MockMvc mockMvc;

    private ObjectMapper objectMapper;

    private DogResponse dogResponse;

    @BeforeEach
    void setUp() {

        DogController dogController =
                new DogController(dogService);

        mockMvc = MockMvcBuilders
                .standaloneSetup(dogController)
                .setControllerAdvice(
                        new GlobalExceptionHandler()
                )
                .build();

        objectMapper = new ObjectMapper();

        dogResponse = new DogResponse();

        dogResponse.setId(1L);
        dogResponse.setBreed("labrador");
        dogResponse.setSubBreeds(
                List.of("american")
        );
        dogResponse.setCreatedAt(
                LocalDateTime.of(
                        2026,
                        7,
                        15,
                        10,
                        0
                )
        );
        dogResponse.setUpdatedAt(
                LocalDateTime.of(
                        2026,
                        7,
                        15,
                        10,
                        0
                )
        );
    }

    @Test
    void getAllDogs_shouldReturn200() throws Exception {

        when(dogService.getAllDogs())
                .thenReturn(List.of(dogResponse));

        mockMvc.perform(
                        get("/api/dogs")
                )
                .andExpect(status().isOk())
                .andExpect(
                        jsonPath("$[0].id")
                                .value(1)
                )
                .andExpect(
                        jsonPath("$[0].breed")
                                .value("labrador")
                )
                .andExpect(
                        jsonPath("$[0].subBreeds[0]")
                                .value("american")
                );

        verify(dogService).getAllDogs();
    }

    @Test
    void getDogById_shouldReturn200() throws Exception {

        when(dogService.getDogById(1L))
                .thenReturn(dogResponse);

        mockMvc.perform(
                        get("/api/dogs/{id}", 1L)
                )
                .andExpect(status().isOk())
                .andExpect(
                        jsonPath("$.id")
                                .value(1)
                )
                .andExpect(
                        jsonPath("$.breed")
                                .value("labrador")
                );

        verify(dogService).getDogById(1L);
    }

    @Test
    void getDogById_shouldReturn404WhenNotFound()
            throws Exception {

        when(dogService.getDogById(999L))
                .thenThrow(
                        new DogNotFoundException(999L)
                );

        mockMvc.perform(
                        get("/api/dogs/{id}", 999L)
                )
                .andExpect(status().isNotFound())
                .andExpect(
                        jsonPath("$.status")
                                .value(404)
                )
                .andExpect(
                        jsonPath("$.error")
                                .value("Not Found")
                )
                .andExpect(
                        jsonPath("$.message")
                                .value(
                                        "Dog not found with id: 999"
                                )
                );
    }

    @Test
    void createDog_shouldReturn201() throws Exception {

        DogRequest request = new DogRequest();

        request.setBreed("goldendoodle");

        request.setSubBreeds(
                List.of(
                        "miniature",
                        "standard"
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
                dogService.createDog(
                        any(DogRequest.class)
                )
        ).thenReturn(createdResponse);

        mockMvc.perform(
                        post("/api/dogs")
                                .contentType(
                                        MediaType.APPLICATION_JSON
                                )
                                .content(
                                        objectMapper.writeValueAsString(
                                                request
                                        )
                                )
                )
                .andExpect(status().isCreated())
                .andExpect(
                        jsonPath("$.id")
                                .value(2)
                )
                .andExpect(
                        jsonPath("$.breed")
                                .value("goldendoodle")
                )
                .andExpect(
                        jsonPath("$.subBreeds.length()")
                                .value(2)
                );

        verify(dogService)
                .createDog(any(DogRequest.class));
    }

    @Test
    void createDog_shouldReturn409ForDuplicateBreed()
            throws Exception {

        DogRequest request = new DogRequest();

        request.setBreed("labrador");

        request.setSubBreeds(List.of());

        when(
                dogService.createDog(
                        any(DogRequest.class)
                )
        ).thenThrow(
                new DuplicateBreedException(
                        "labrador"
                )
        );

        mockMvc.perform(
                        post("/api/dogs")
                                .contentType(
                                        MediaType.APPLICATION_JSON
                                )
                                .content(
                                        objectMapper.writeValueAsString(
                                                request
                                        )
                                )
                )
                .andExpect(status().isConflict())
                .andExpect(
                        jsonPath("$.status")
                                .value(409)
                )
                .andExpect(
                        jsonPath("$.error")
                                .value("Conflict")
                )
                .andExpect(
                        jsonPath("$.message")
                                .value(
                                        "Dog breed already exists: labrador"
                                )
                );
    }

    @Test
    void createDog_shouldReturn400ForInvalidRequest()
            throws Exception {

        DogRequest request = new DogRequest();

        request.setBreed("");

        request.setSubBreeds(List.of());

        mockMvc.perform(
                        post("/api/dogs")
                                .contentType(
                                        MediaType.APPLICATION_JSON
                                )
                                .content(
                                        objectMapper.writeValueAsString(
                                                request
                                        )
                                )
                )
                .andExpect(status().isBadRequest())
                .andExpect(
                        jsonPath("$.status")
                                .value(400)
                )
                .andExpect(
                        jsonPath("$.message")
                                .value("Validation failed")
                )
                .andExpect(
                        jsonPath(
                                "$.validationErrors.breed"
                        ).value(
                                "Breed name is required"
                        )
                );
    }

    @Test
    void updateDog_shouldReturn200() throws Exception {

        DogRequest request = new DogRequest();

        request.setBreed("labrador");

        request.setSubBreeds(
                List.of("american")
        );

        when(
                dogService.updateDog(
                        any(Long.class),
                        any(DogRequest.class)
                )
        ).thenReturn(dogResponse);

        mockMvc.perform(
                        put("/api/dogs/{id}", 1L)
                                .contentType(
                                        MediaType.APPLICATION_JSON
                                )
                                .content(
                                        objectMapper.writeValueAsString(
                                                request
                                        )
                                )
                )
                .andExpect(status().isOk())
                .andExpect(
                        jsonPath("$.id")
                                .value(1)
                )
                .andExpect(
                        jsonPath("$.breed")
                                .value("labrador")
                );

        verify(dogService)
                .updateDog(
                        any(Long.class),
                        any(DogRequest.class)
                );
    }

    @Test
    void deleteDog_shouldReturn204() throws Exception {

        doNothing()
                .when(dogService)
                .deleteDog(1L);

        mockMvc.perform(
                        delete("/api/dogs/{id}", 1L)
                )
                .andExpect(
                        status().isNoContent()
                )
                .andExpect(
                        content().string("")
                );

        verify(dogService).deleteDog(1L);
    }
}