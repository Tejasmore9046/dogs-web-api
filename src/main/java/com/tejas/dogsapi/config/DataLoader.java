package com.tejas.dogsapi.config;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.tejas.dogsapi.entity.Dog;
import com.tejas.dogsapi.entity.SubBreed;
import com.tejas.dogsapi.repository.DogRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

@Component
public class DataLoader implements CommandLineRunner {

    private final DogRepository dogRepository;
    private final ObjectMapper objectMapper;

    public DataLoader(
            DogRepository dogRepository,
            ObjectMapper objectMapper
    ) {
        this.dogRepository = dogRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public void run(String... args) throws Exception {

        ClassPathResource resource =
                new ClassPathResource("dogs.json");

        int importedCount = 0;
        int skippedCount = 0;

        try (InputStream inputStream =
                     resource.getInputStream()) {

            Map<String, List<String>> dogData =
                    objectMapper.readValue(
                            inputStream,
                            new TypeReference<
                                    Map<String, List<String>>
                                    >() {
                            }
                    );

            for (Map.Entry<String, List<String>> entry
                    : dogData.entrySet()) {

                String breed = entry.getKey()
                        .trim()
                        .toLowerCase();

                if (dogRepository
                        .existsByBreedIgnoreCase(breed)) {

                    skippedCount++;

                    continue;
                }

                Dog dog = new Dog();

                dog.setBreed(breed);

                for (String subBreedName
                        : entry.getValue()) {

                    String normalizedSubBreed =
                            subBreedName
                                    .trim()
                                    .toLowerCase();

                    if (normalizedSubBreed.isBlank()) {
                        continue;
                    }

                    SubBreed subBreed =
                            new SubBreed();

                    subBreed.setName(
                            normalizedSubBreed
                    );

                    dog.addSubBreed(subBreed);
                }

                dogRepository.save(dog);

                importedCount++;
            }
        }

        System.out.println(
                "Dog data import completed. Imported: "
                        + importedCount
                        + ", Skipped: "
                        + skippedCount
        );
    }
}