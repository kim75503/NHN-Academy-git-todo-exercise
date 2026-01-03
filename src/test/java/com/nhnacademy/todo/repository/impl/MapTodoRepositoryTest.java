package com.nhnacademy.todo.repository.impl;

import static org.junit.jupiter.api.Assertions.*;

import com.nhnacademy.todo.model.Todo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

class MapTodoRepositoryTest {
    // TODO#8-1: MapTodoRepository의 기능을 테스트합니다.

    private MapTodoRepository repository;
    private Todo testTodo;

    /**
     * @BeforeEach 는 각 테스트 메서드 실행 전에 호출되어 테스트 환경을 초기화합니다.
     * 여기서는 새로운 저장소를 생성하고 테스트 데이터를 준비합니다.
     * 참고: https://junit.org/junit5/docs/current/user-guide/#writing-tests-annotations
     */
    @BeforeEach
    void setUp() {
        repository = new MapTodoRepository();
        testTodo = new Todo(1L, "Test Todo", "Test Description", LocalDate.now());
    }

    @Test
    @DisplayName("Todo 저장 테스트")
    void save() {
        // TODO#8-2: 할 일을 저장소에 저장하는 기능을 테스트하세요.
        // 예시: Optional<Todo> saved = repository.save(testTodo);
        //      assertTrue(saved.isPresent());
        Optional<Todo> saved = repository.save(testTodo);
        assertTrue(saved.isPresent());
        assertEquals(testTodo, saved.get());
    }

    @Test
    @DisplayName("모든 Todo 조회 테스트")
    void findAll() {
        // TODO#8-3: 모든 할 일을 조회하는 기능을 테스트하세요.
    }

    @Test
    @DisplayName("ID로 Todo 조회 테스트")
    void findById() {
        // TODO#8-4: ID로 할 일을 조회하는 기능을 테스트하세요.
    }

    @Test
    @DisplayName("Todo 업데이트 테스트")
    void update() {
        // TODO#8-5: ID가 존재할 때 할 일을 수정하는 기능을 테스트하세요.
    }

    @Test
    @DisplayName("ID로 Todo 삭제 테스트")
    void deleteById() {
        // TODO#8-6: ID에 해당하는 할 일을 삭제하는 기능을 테스트하세요.
    }

    @Test
    @DisplayName("제목으로 Todo 검색 테스트")
    void findAllByTitleContains() {
        // TODO#8-7: 제목 키워드로 검색하는 기능을 테스트하세요.
    }

    @Test
    @DisplayName("마감일로 Todo 검색 테스트")
    void findAllByDueDate() {
        // TODO#8-8: 특정 날짜로 검색하는 기능을 테스트하세요.
    }

    @Test
    @DisplayName("기간 내 Todo 검색 테스트")
    void findAllByDueDateBetween() {
        // TODO#8-9: 기간 내의 할 일을 검색하는 기능을 테스트하세요.
    }

    @Test
    @DisplayName("ID 존재 여부 확인 테스트")
    void existsById() {
        // TODO#8-10: ID 존재 여부 확인 기능을 테스트하세요.
    }

    // TODO#8-11: MapTodoRepositoryTest 작성이 완료되었습니다. 다음 단계인 ListTodoRepository(TODO#9)로 넘어가세요.
}