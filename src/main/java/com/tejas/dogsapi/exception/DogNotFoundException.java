package com.tejas.dogsapi.exception;

public class DogNotFoundException
        extends RuntimeException {

    public DogNotFoundException(Long id) {

        super("Dog not found with id: " + id);
    }
}