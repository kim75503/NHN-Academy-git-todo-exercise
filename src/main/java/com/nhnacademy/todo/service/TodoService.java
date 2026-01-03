package com.nhnacademy.todo.service;

import com.nhnacademy.todo.model.Todo;
import com.nhnacademy.todo.model.TodoStatus;

import java.time.LocalDate;
import java.util.List;

public interface TodoService {

    // 등록
    void register(String title, LocalDate dueDate);

    void register(String title, String description, LocalDate dueDate);

    // 전체 조회
    List<Todo> findAll();

    // 내용 수정 (제목, 날짜)
    void updateTodo(Long id, String newTitle, String description, LocalDate newDueDate);

    // 완료 여부 변경 (Toggle 방식)
    void updateStatus(Long id, TodoStatus todoStatus);

    // 삭제
    void remove(Long id);

    // 검색 기능들
    List<Todo> searchByTitle(String keyword);
    List<Todo> searchByDate(LocalDate date);
    List<Todo> searchByRange(LocalDate startDate, LocalDate endDate);

}
