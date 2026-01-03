package com.nhnacademy.todo.exception;

public class TodoNotFoundException extends RuntimeException{
    public TodoNotFoundException(long id) {
        super("id: [%d] not found".formatted(id));
    }
}
