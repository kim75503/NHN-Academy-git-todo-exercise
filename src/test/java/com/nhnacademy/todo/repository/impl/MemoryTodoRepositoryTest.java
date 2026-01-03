package com.nhnacademy.todo.repository.impl;

import static org.junit.jupiter.api.Assertions.*;

import com.nhnacademy.todo.model.Todo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

class MemoryTodoRepositoryTest {
    private MemoryTodoRepository repository;
    private Todo testTodo;

    @BeforeEach
    void setUp() {
        repository = new MemoryTodoRepository();
        testTodo = new Todo(1L, "Test Todo", "Test Description", LocalDate.now());
    }

    @Test
    @DisplayName("Todo 저장 테스트")
    void save() {
        Optional<Todo> saved = repository.save(testTodo);
        assertTrue(saved.isPresent());
        assertEquals(testTodo, saved.get());
    }

    @Test
    @DisplayName("모든 Todo 조회 테스트")
    void findAll() {
        repository.save(testTodo);
        List<Todo> todos = repository.findAll();
        assertFalse(todos.isEmpty());
        assertEquals(1, todos.size());
        assertEquals(testTodo, todos.get(0));
    }

    @Test
    @DisplayName("ID로 Todo 조회 테스트")
    void findById() {
        repository.save(testTodo);
        Optional<Todo> found = repository.findById(1L);
        assertTrue(found.isPresent());
        assertEquals(testTodo, found.get());
    }

    @Test
    @DisplayName("Todo 업데이트 테스트")
    void update() {
        repository.save(testTodo);
        Todo updateTodo = new Todo(1L, "Updated Todo", "Updated Description", LocalDate.now());
        boolean updated = repository.update(1L, updateTodo);
        assertTrue(updated);
        Optional<Todo> found = repository.findById(1L);
        assertEquals("Updated Todo", found.get().getTitle());
    }

    @Test
    @DisplayName("ID로 Todo 삭제 테스트")
    void deleteById() {
        repository.save(testTodo);
        boolean deleted = repository.deleteById(1L);
        assertTrue(deleted);
        assertTrue(repository.findById(1L).isEmpty());
    }

    @Test
    @DisplayName("제목으로 Todo 검색 테스트")
    void findAllByTitleContains() {
        repository.save(testTodo);
        List<Todo> found = repository.findAllByTitleContains("Test");
        assertFalse(found.isEmpty());
        assertEquals(1, found.size());
    }

    @Test
    @DisplayName("마감일로 Todo 검색 테스트")
    void findAllByDueDate() {
        repository.save(testTodo);
        List<Todo> found = repository.findAllByDueDate(LocalDate.now());
        assertFalse(found.isEmpty());
        assertEquals(1, found.size());
    }

    @Test
    @DisplayName("기간 내 Todo 검색 테스트")
    void findAllByDueDateBetween() {
        repository.save(testTodo);
        List<Todo> found = repository.findAllByDueDateBetween(
                LocalDate.now().minusDays(1),
                LocalDate.now().plusDays(1)
        );
        assertFalse(found.isEmpty());
        assertEquals(1, found.size());
    }

    @Test
    @DisplayName("ID 존재 여부 확인 테스트")
    void existsById() {
        repository.save(testTodo);
        assertTrue(repository.existsById(1L));
        assertFalse(repository.existsById(2L));
    }
}