package com.nhnacademy.todo.validation;

import java.time.LocalDate;

public class TodoValidator {
    public static void validateFields(long id, String title, LocalDate dueDate) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID는 양수여야 합니다");
        }
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("제목이 null이거나 비어있을 수 없습니다");
        }
        if (dueDate == null) {
            throw new IllegalArgumentException("마감일이 null일 수 없습니다");
        }
        if (dueDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("마감일은 과거일 수 없습니다");
        }
    }

    public static void validateUpdateFields(String title, LocalDate dueDate) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("제목이 null이거나 비어있을 수 없습니다");
        }
        if (dueDate == null) {
            throw new IllegalArgumentException("마감일이 null일 수 없습니다");
        }
        if (dueDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("마감일은 과거일 수 없습니다");
        }
    }
}
