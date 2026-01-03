package com.nhnacademy.todo.exception;

public class DuplicateIdException extends RuntimeException{
    public DuplicateIdException(long id) {
        super("id: [%d] already exists".formatted(id));
    }
}
