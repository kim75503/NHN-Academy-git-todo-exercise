package com.nhnacademy.todo.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

class TodoTest {

    private Todo todo;
    private static final Long ID = 1L;
    private static final String TITLE = "Test Todo";
    private static final String DESCRIPTION = "Test Description";
    private static final LocalDate DUE_DATE = LocalDate.now();

    @BeforeEach
    @DisplayName("각 테스트 전에 Todo 객체 생성")
    void setUp() {
        todo = new Todo(ID, TITLE, DESCRIPTION, DUE_DATE);
    }

    @Test
    @DisplayName("생성자와 getter 메서드 테스트")
    void testConstructorAndGetters() {
        assertAll(
                () -> assertEquals(ID, todo.getId()),
                () -> assertEquals(TITLE, todo.getTitle()),
                () -> assertEquals(DESCRIPTION, todo.getDescription()),
                () -> assertEquals(DUE_DATE, todo.getDueDate()),
                () -> assertEquals(TodoStatus.READY, todo.getTodoStatus())
        );
    }

    @Test
    @DisplayName("Todo 업데이트 테스트")
    void testUpdate() {
        String newTitle = "Updated Title";
        String newDescription = "Updated Description";
        LocalDate newDueDate = LocalDate.now().plusDays(1);

        todo.update(newTitle, newDescription, newDueDate);

        assertAll(
                () -> assertEquals(newTitle, todo.getTitle()),
                () -> assertEquals(newDescription, todo.getDescription()),
                () -> assertEquals(newDueDate, todo.getDueDate())
        );
    }

    @Test
    @DisplayName("Todo 상태 업데이트 테스트")
    void testUpdateTodoStatus() {
        todo.updateTodoStatus(TodoStatus.COMPLETED);
        assertEquals(TodoStatus.COMPLETED, todo.getTodoStatus());
    }

    @Test
    @DisplayName("null 제목으로 Todo 생성 시 예외 발생 테스트")
    void testConstructorWithNullTitle() {
        assertThrows(IllegalArgumentException.class, () ->
                new Todo(ID, null, DESCRIPTION, DUE_DATE)
        );
    }

    @Test
    @DisplayName("빈 제목으로 Todo 생성 시 예외 발생 테스트")
    void testConstructorWithEmptyTitle() {
        assertThrows(IllegalArgumentException.class, () ->
                new Todo(ID, "", DESCRIPTION, DUE_DATE)
        );
    }

    @Test
    @DisplayName("잘못된 제목으로 Todo 업데이트 시 예외 발생 테스트")
    void testUpdateWithInvalidTitle() {
        assertThrows(IllegalArgumentException.class, () ->
                todo.update(null, DESCRIPTION, DUE_DATE)
        );
    }
}