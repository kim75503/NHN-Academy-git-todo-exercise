package com.nhnacademy.todo.service;

import com.nhnacademy.todo.model.Todo;
import com.nhnacademy.todo.model.TodoStatus;

import java.time.LocalDate;
import java.util.List;

public interface TodoService {

    // TODO#17-1: 새로운 할 일을 등록합니다.
    void register(String title, LocalDate dueDate);

    // TODO#17-2: 설명이 포함된 새로운 할 일을 등록합니다.
    void register(String title, String description, LocalDate dueDate);

    // TODO#17-3: 모든 할 일 목록을 반환합니다.
    List<Todo> findAll();

    // TODO#17-4: ID에 해당하는 할 일의 제목, 설명, 마감일을 수정합니다.
    void updateTodo(Long id, String newTitle, String description, LocalDate newDueDate);

    // TODO#17-5: ID에 해당하는 할 일의 상태를 변경합니다.
    void updateStatus(Long id, TodoStatus todoStatus);

    // TODO#17-6: ID에 해당하는 할 일을 삭제합니다.
    void remove(Long id);

    // TODO#17-7: 제목으로 할 일을 검색합니다.
    List<Todo> searchByTitle(String keyword);

    // TODO#17-8: 날짜로 할 일을 검색합니다.
    List<Todo> searchByDate(LocalDate date);

    // TODO#17-9: 기간으로 할 일을 검색합니다.
    List<Todo> searchByRange(LocalDate startDate, LocalDate endDate);

}
