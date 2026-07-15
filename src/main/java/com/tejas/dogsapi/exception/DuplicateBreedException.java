package com.tejas.dogsapi.exception;

public class DuplicateBreedException extends RuntimeException {

    public DuplicateBreedException(String breed) {
        super("Dog breed already exists: " + breed);
    }
}