package com.nhnacademy.todo.service.impl;

import com.nhnacademy.todo.exception.AlreadyInStatusException;
import com.nhnacademy.todo.exception.DuplicateIdException;
import com.nhnacademy.todo.exception.InvalidSearchConditionException;
import com.nhnacademy.todo.exception.TodoNotFoundException;
import com.nhnacademy.todo.model.Todo;
import com.nhnacademy.todo.model.TodoStatus;
import com.nhnacademy.todo.repository.TodoRepository;
import com.nhnacademy.todo.service.TodoService;
import com.nhnacademy.todo.util.IdGenerator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class DefaultTodoService implements TodoService {
    Logger log = LoggerFactory.getLogger(DefaultTodoService.class);

    private final TodoRepository todoRepository;

    public DefaultTodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @Override
    public void register(String title, LocalDate dueDate) {
        long id = IdGenerator.increaseAndGet();

        if (todoRepository.existsById(id)) {
            throw new DuplicateIdException(id);
        }

        Todo todo = new Todo(id, title, dueDate);
        todoRepository.save(todo);
    }

    @Override
    public void register(String title, String description, LocalDate dueDate) {
        long id = IdGenerator.increaseAndGet();

        if (todoRepository.existsById(id)) {
            throw new DuplicateIdException(id);
        }

        Todo todo = new Todo(id, title, description, dueDate);
        todoRepository.save(todo);
    }

    @Override
    public List<Todo> findAll() {
        return todoRepository.findAll();
    }

    @Override
    public void updateTodo(Long id, String title, String description, LocalDate dutedate) {
        Optional<Todo> todoOptional = todoRepository.findById(id);

        if(todoOptional.isEmpty()){
            throw new TodoNotFoundException(id);
        }

        Todo target = todoOptional.get();
        target.update(title, description, dutedate);
        todoRepository.update(id, target);
    }

    @Override
    public void updateStatus(Long id, TodoStatus todoStatus) {

        Optional<Todo> todoOptional = todoRepository.findById(id);

        if(todoOptional.isEmpty()){
            throw new TodoNotFoundException(id);
        }

        Todo todo = todoOptional.get();

        if(todo.getTodoStatus().equals(todoStatus)){
            throw new AlreadyInStatusException(todoStatus);
        }

        todo.updateTodoStatus(todoStatus);
        todoRepository.update(id, todo);
    }

    @Override
    public void remove(Long id) {
        if(!todoRepository.existsById(id)){
            throw new TodoNotFoundException(id);
        }
        todoRepository.deleteById(id);
    }

    @Override
    public List<Todo> searchByTitle(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            throw new IllegalArgumentException("검색어는 한 글자 이상 입력해야 합니다.");
        }

        List<Todo> results =  todoRepository.findAllByTitleContains(keyword);
        log.info("제목 검색 수행: '{}' (결과: {}건)", keyword, results.size());

        return results;
    }

    @Override
    public List<Todo> searchByDate(LocalDate date) {
        return todoRepository.findAllByDueDate(date);
    }

    @Override
    public List<Todo> searchByRange(LocalDate startDate, LocalDate endDate) {
        if (startDate.isAfter(endDate)) {
            log.warn("기간 검색 실패: 시작일({})이 종료일({})보다 늦음", startDate, endDate);
            throw new InvalidSearchConditionException("시작일은 종료일보다 이전이어야 합니다.");
        }

        return todoRepository.findAllByDueDateBetween(startDate, endDate);
    }
}
