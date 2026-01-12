package com.nhnacademy.todo.repository.impl;


import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.nhnacademy.todo.model.Todo;

class MapTodoRepositoryTest {
    // TODO#8-1: MapTodoRepository의 기능을 테스트합니다.


    private static final Logger log = LoggerFactory.getLogger(MapTodoRepositoryTest.class);

    private MapTodoRepository repository;
    private Todo testTodo;

    /**
     * @BeforeEach 는 각 테스트 메서드 실행 전에 호출되어 테스트 환경을 초기화합니다.
     * 여기서는 새로운 저장소를 생성하고 테스트 데이터를 준비합니다.
     * 참고: https://junit.org/junit5/docs/current/user-guide/#writing-tests-annotations
     */
    @BeforeEach
    void setUp() {
        log.debug("테스트 환경 초기화 시작");
        repository = new MapTodoRepository();
        testTodo = new Todo(1L, "Test Todo", "Test Description", LocalDate.now());
        log.debug("테스트 데이터 생성 완료: {}", testTodo);
    
    }

    @Test
    @DisplayName("Todo 저장 테스트")
    void save() {
        // TODO#8-2: 할 일을 저장소에 저장하는 기능을 테스트하세요.
        // 예시: Optional<Todo> saved = repository.save(testTodo);
        //      assertTrue(saved.isPresent());
        log.debug("Todo 저장 테스트 시작");

        Optional<Todo> saved = repository.save(testTodo);
        assertTrue(saved.isPresent());
        assertEquals(testTodo, saved.get());

        log.debug("Todo 저장 테스트 완료");
    }

    @Test
    @DisplayName("모든 Todo 조회 테스트")
    void findAll() {
        // TODO#8-3: 모든 할 일을 조회하는 기능을 테스트하세요.
        log.debug("모든 Todo 조회 테스트 시작");
        repository.save(testTodo);
        
        List<Todo> todos = repository.findAll();
        log.debug("조회된 Todo 개수: {}", todos.size());

        assertEquals(1, todos.size());
        assertTrue(todos.contains(testTodo));
        log.debug("모든 Todo 조회 테스트 완료");
    }

    @Test
    @DisplayName("ID로 Todo 조회 테스트")
    void findById() {
         // TODO#8-4: ID로 할 일을 조회하는 기능을 테스트하세요.
        log.debug("ID로 Todo 조회 테스트 시작");
        
        repository.save(testTodo);
        log.debug("테스트 데이터 저장 완료: ID={}", testTodo.getId());

        Optional<Todo> found = repository.findById(testTodo.getId());
        log.debug("조회 결과: {}", found);

        assertTrue(found.isPresent());
        assertEquals(testTodo, found.get());
        assertEquals("Test Todo", found.get().getTitle());
        
        log.debug("ID로 Todo 조회 테스트 완료");
    }

    @Test
    @DisplayName("Todo 업데이트 테스트")
    void update() {
        // TODO#8-5: ID가 존재할 때 할 일을 수정하는 기능을 테스트하세요.
        log.debug("Todo 업데이트 테스트 시작");
        
        repository.save(testTodo);
        log.debug("원본 Todo 저장 완료: {}", testTodo);

        Todo updateTodo = new Todo(testTodo.getId(), "New Title", "New Description", LocalDate.now().plusDays(1));
        log.debug("업데이트할 Todo 생성: {}", updateTodo);
        
        boolean result = repository.update(testTodo.getId(), updateTodo);
        log.debug("업데이트 결과: {}", result);
        
        assertTrue(result);

        Optional<Todo> updated = repository.findById(testTodo.getId());
        log.debug("업데이트 후 조회 결과: {}", updated);
        
        assertTrue(updated.isPresent());
        assertEquals("New Title", updated.get().getTitle());
        assertEquals("New Description", updated.get().getDescription());
        assertEquals(updateTodo.getDueDate(), updated.get().getDueDate());
        
        log.debug("Todo 업데이트 테스트 완료");
    }

    @Test
    @DisplayName("ID로 Todo 삭제 테스트")
    void deleteById() {
        // TODO#8-6: ID에 해당하는 할 일을 삭제하는 기능을 테스트하세요.
        log.debug("ID로 Todo 삭제 테스트 시작");
        
        repository.save(testTodo);
        log.debug("테스트 데이터 저장 완료: ID={}", testTodo.getId());

        Optional<Todo> found = repository.findById(testTodo.getId());
        log.debug("삭제 전 조회 결과: {}", found);

        boolean deleted = repository.deleteById(testTodo.getId());
        log.debug("삭제 결과: {}", deleted);
        
        assertTrue(deleted);
        assertTrue(repository.findById(testTodo.getId()).isEmpty());
        
        log.debug("ID로 Todo 삭제 테스트 완료");
    }

    @Test
    @DisplayName("제목으로 Todo 검색 테스트")
    void findAllByTitleContains() {
        // TODO#8-7: 제목 키워드로 검색하는 기능을 테스트하세요.
        log.debug("제목으로 Todo 검색 테스트 시작");
        
        repository.save(testTodo);
        log.debug("테스트 데이터 저장 완료");

        List<Todo> result = repository.findAllByTitleContains("Test");
        log.debug("검색 키워드 'Test'로 찾은 결과 개수: {}", result.size());

        assertEquals(1, result.size());
        assertTrue(result.contains(testTodo));
        
        log.debug("제목으로 Todo 검색 테스트 완료");
    }

    @Test
    @DisplayName("마감일로 Todo 검색 테스트")
    void findAllByDueDate() {
        // TODO#8-8: 특정 날짜로 검색하는 기능을 테스트하세요.
        log.debug("마감일로 Todo 검색 테스트 시작");
        
        repository.save(testTodo);
        log.debug("테스트 데이터 저장 완료: 마감일={}", testTodo.getDueDate());

        List<Todo> found = repository.findAllByDueDate(testTodo.getDueDate());
        log.debug("마감일로 찾은 결과 개수: {}", found.size());

        assertEquals(1, found.size(), "마감일 검색 결과 개수");
        assertTrue(found.stream().anyMatch(todo -> todo.getId() == testTodo.getId()));
        
        log.debug("마감일로 Todo 검색 테스트 완료");
    }

    @Test
    @DisplayName("기간 내 Todo 검색 테스트")
    void findAllByDueDateBetween() {
        // TODO#8-9: 기간 내의 할 일을 검색하는 기능을 테스트하세요.
        log.debug("기간 내 Todo 검색 테스트 시작");
        
        repository.save(testTodo);
        log.debug("테스트 데이터 저장 완료");
        
        LocalDate start = LocalDate.now();
        LocalDate end = LocalDate.now().plusDays(1);
        log.debug("검색 기간: {} ~ {}", start, end);

        List<Todo> result = repository.findAllByDueDateBetween(start, end);
        log.debug("기간 내 검색 결과 개수: {}", result.size());

        assertEquals(1, result.size());
        assertTrue(result.stream().allMatch(todo -> 
            !todo.getDueDate().isBefore(start) && !todo.getDueDate().isAfter(end)
        ));
        
        log.debug("기간 내 Todo 검색 테스트 완료");
    }

    @Test
    @DisplayName("ID 존재 여부 확인 테스트")
    void existsById() {
        // TODO#8-10: ID 존재 여부 확인 기능을 테스트하세요.
        log.debug("ID 존재 여부 확인 테스트 시작");
        
        repository.save(testTodo);
        log.debug("테스트 데이터 저장 완료: ID={}", testTodo.getId());

        boolean exists = repository.existsById(testTodo.getId());
        log.debug("ID {} 존재 여부: {}", testTodo.getId(), exists);
        
        assertTrue(exists);
        
        log.debug("ID 존재 여부 확인 테스트 완료");
    }
    // TODO#8-11: MapTodoRepositoryTest 작성이 완료되었습니다. 다음 단계인 ListTodoRepository(TODO#9)로 넘어가세요.
}