package com.nhnacademy.todo.repository;

import com.nhnacademy.todo.model.Todo;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TodoRepository {
    
    // 저장 (Create)
    Optional<Todo> save(Todo todo);

    // 전체 조회 (Read)
    List<Todo> findAll();

    // ID로 단건 조회 (수정/삭제 전 확인용)
    Optional<Todo> findById(Long id);

    // 정보 수정 (Update) - 성공 시 true
    boolean update(Long id, Todo updateTodo);

    // 삭제 (Delete) - 성공 시 true
    boolean deleteById(Long id);
    
    // 검색 기능들
    List<Todo> findAllByTitleContains(String keyword);
    List<Todo> findAllByDueDate(LocalDate date);
    List<Todo> findAllByDueDateBetween(LocalDate startDate, LocalDate endDate);

    // ID 존재 여부 확인
    boolean existsById(Long id);
}
