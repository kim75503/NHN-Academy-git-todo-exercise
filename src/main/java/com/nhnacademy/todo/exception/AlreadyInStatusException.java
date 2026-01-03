package com.nhnacademy.todo.exception;

import com.nhnacademy.todo.model.TodoStatus;

public class AlreadyInStatusException extends RuntimeException{
    public AlreadyInStatusException(TodoStatus status) {
        super("이미 [%s] 상태입니다.".formatted(status.name()));
    }
}
