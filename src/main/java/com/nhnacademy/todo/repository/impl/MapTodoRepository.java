package com.nhnacademy.todo.repository.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import com.nhnacademy.todo.exception.DuplicateIdException;
import com.nhnacademy.todo.exception.TodoNotFoundException;
import com.nhnacademy.todo.model.Todo;
import com.nhnacademy.todo.repository.TodoRepository;

/**
 * Map(ConcurrentHashMap)을 기반으로 하는 Todo 저장소 구현체입니다.
 * TodoRepository 인터페이스의 구현체 중 하나로, 메모리 상에서 데이터를 관리합니다.
 */
public class MapTodoRepository implements TodoRepository {
    // TODO#7-1: 데이터를 저장할 Map을 정의합니다. (동시성을 고려하여 ConcurrentHashMap 사용 권장)
    protected final Map<Long, Todo> storage = new ConcurrentHashMap<>();

    @Override
    public Optional<Todo> save(Todo todo) {
        
        // TODO#7-2: 할 일을 저장소에 저장합니다.
        // Optional.ofNullable() 또는 Optional.of()를 사용하여 결과를 반환하세요.
        if (todo == null) 
            return Optional.empty();
    

        if (storage.containsKey(todo.getId())) 
            throw new DuplicateIdException(todo.getId());
    

        storage.put(todo.getId(), todo);
        return Optional.of(todo);
    }

    @Override
    public List<Todo> findAll() {
        // TODO#7-3: 저장된 모든 할 일을 반환합니다.
        List<Todo> todolist = new ArrayList<>();
       for(Todo todo : storage.values()){
         todolist.add(todo);
       }
        return todolist;
    }

    @Override
    public Optional<Todo> findById(Long id) {
        // TODO#7-4: ID로 할 일을 조회합니다.
        // Map의 get() 결과를 Optional로 감싸서 반환하세요.

        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public boolean update(Long id, Todo updateTodo) {
        // TODO#7-5: ID가 존재하면 할 일을 수정합니다.
        
        Todo temp = storage.get(id);

        if(temp == null){
            throw new TodoNotFoundException(id);
        }

        temp.update(updateTodo.getTitle(), updateTodo.getDescription(), updateTodo.getDueDate());

        return true;
        
    }

    @Override
    public boolean deleteById(Long id) {
        // TODO#7-6: ID에 해당하는 할 일을 삭제합니다.
        if (storage.remove(id) == null) {
            throw new TodoNotFoundException(id);
        }

        return true;
    }

    @Override
    public List<Todo> findAllByTitleContains(String keyword) {
        // TODO#7-7: 제목 키워드 검색 기능을 구현합니다. (Stream API 사용 권장)

        return  storage.values().stream()
                .filter(todo -> todo.getTitle().contains(keyword))
                .toList();
    }

    @Override
    public List<Todo> findAllByDueDate(LocalDate date) {
        // TODO#7-8: 특정 날짜 검색 기능을 구현합니다.
        
        return storage.values().stream()
                    .filter(todo -> todo.getDueDate().equals(date))
                    .toList();
    }

    @Override
    public List<Todo> findAllByDueDateBetween(LocalDate startDate, LocalDate endDate) {
        // TODO#7-9: 기간 검색 기능을 구현합니다.
        return storage.values().stream()
                    .filter(todo -> !todo.getDueDate().isBefore(startDate) &&
                                    !todo.getDueDate().isAfter(endDate))
                                    .toList();
    }

    @Override
    public boolean existsById(Long id) {
        // TODO#7-10: ID 존재 여부를 확인합니다.

        if(storage.containsKey(id)){
            return true;
        }else
            return false;


    }

    // TODO#8-1: MapTodoRepository 구현이 완료되었습니다. MapTodoRepositoryTest.java의 테스트 코드를 작성하고 검증하세요.
    // 검증이 완료되면 다음 단계인 ListTodoRepository(TODO#9)로 넘어가세요.
}
