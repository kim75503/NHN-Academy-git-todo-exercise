package com.nhnacademy.todo.repository.impl;

import com.nhnacademy.todo.model.Todo;
import com.nhnacademy.todo.repository.TodoRepository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class MemoryTodoRepository implements TodoRepository {
    private final Map<Long, Todo> storage = new ConcurrentHashMap<>();

    @Override
    public Optional<Todo> save(Todo todo) {
        storage.put(todo.getId(), todo);
        return Optional.of(todo);
    }

    @Override
    public List<Todo> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<Todo> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public boolean update(Long id, Todo updateTodo) {
        if (storage.containsKey(id)) {
            storage.replace(id, updateTodo);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteById(Long id) {
        return storage.remove(id) != null;
    }

    @Override
    public List<Todo> findAllByTitleContains(String keyword) {

//        return storage.values().stream()
//                .filter(todo -> Optional.ofNullable(todo.getTitle())
//                        .map(title -> title.contains(keyword))
//                        .orElse(false))
//                .collect(Collectors.toList());

        List<Todo> result = new ArrayList<>();
        for (Todo todo : storage.values()) {
            String title = todo.getTitle();
            if (title != null && title.contains(keyword)) {
                result.add(todo);
            }
        }
        return result;
    }

    @Override
    public List<Todo> findAllByDueDate(LocalDate date) {
        return storage.values().stream()
                .filter(todo -> Optional.ofNullable(todo.getDueDate())
                        .map(dueDate -> dueDate.equals(date))
                        .orElse(false))
                .collect(Collectors.toList());
    }

    @Override
    public List<Todo> findAllByDueDateBetween(LocalDate startDate, LocalDate endDate) {
        return storage.values().stream()
                .filter(todo -> Optional.ofNullable(todo.getDueDate())
                        .map(dueDate -> !dueDate.isBefore(startDate) && !dueDate.isAfter(endDate))
                        .orElse(false))
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsById(Long id) {
        return storage.containsKey(id);
    }

}
