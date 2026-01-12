package com.nhnacademy.todo.repository.impl;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.nhnacademy.todo.exception.DuplicateIdException;
import com.nhnacademy.todo.exception.InvalidSearchConditionException;
import com.nhnacademy.todo.model.Todo;
import com.nhnacademy.todo.repository.TodoRepository;

/**
 * List(ArrayList)를 기반으로 하는 Todo 저장소 구현체입니다.
 * MapTodoRepository와 동일한 인터페이스(TodoRepository)를 구현하고 있어,
 * 상황에 따라 Map 방식이나 List 방식 중 하나를 선택해서 사용할 수 있는 다형성을 보여줍니다.
 */
public class ListTodoRepository implements TodoRepository {
    // TODO#9-1: 데이터를 저장할 List를 정의합니다.
    protected final List<Todo> storage = new ArrayList<>();

    @Override
    public Optional<Todo> save(Todo todo) {
        // TODO#9-2: 할 일을 저장소에 저장합니다.
        // 성공 시 Optional.of(todo)를, 실패 시 Optional.empty()를 반환하도록 고려해보세요.
        if(todo == null){
            return Optional.empty();
        }
        boolean exists = storage.stream()
            .anyMatch(t -> t.getId() == todo.getId());

        if (exists) 
            throw new DuplicateIdException(todo.getId());

        storage.add(todo);
        return Optional.of(todo);

    }

    @Override
    public List<Todo> findAll() {
        // TODO#9-3: 저장된 모든 할 일을 반환합니다.

        return new ArrayList<>(storage);
    }

    @Override
    public Optional<Todo> findById(Long id) {
        // TODO#9-4: ID로 할 일을 조회합니다. (Stream API 사용 권장)
        // filter()와 findFirst()를 사용하면 자연스럽게 Optional을 반환할 수 있습니다.
        if(id == null)
            return Optional.empty();

        return storage.stream()
                .filter(t -> t.getId() == id)
                .findFirst();
         
    }

    @Override
    public boolean update(Long id, Todo updateTodo) {
        // TODO#9-5: ID가 존재하면 할 일을 수정합니다.
        if(id == null || updateTodo == null)
            return false;

        for(Todo t : storage){
            if(t.getId() == id){
                t.update(updateTodo.getTitle(), updateTodo.getDescription(), updateTodo.getDueDate());
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean deleteById(Long id) {
        // TODO#9-6: ID에 해당하는 할 일을 삭제합니다. (removeIf 사용 권장)
         if(id == null)
            return false;

        return storage.removeIf(t -> t.getId() == id);
    }

    @Override
    public List<Todo> findAllByTitleContains(String keyword) {
        // TODO#9-7: 제목 키워드 검색 기능을 구현합니다.

        if(keyword == null || keyword.isBlank()){
            throw new InvalidSearchConditionException("검색 조건이 유효하지 않습니다.");
        }
        
        List<Todo> todos = new ArrayList<>();
        for(Todo t : storage){
            if(t.getTitle().contains(keyword)){
                todos.add(t);
            }
            
        }
        return todos;
    }

    @Override
    public List<Todo> findAllByDueDate(LocalDate date) {
        // TODO#9-8: 특정 날짜 검색 기능을 구현합니다.
        if (date == null) 
            throw new InvalidSearchConditionException("검색 날짜는 null일 수 없습니다.");
        
        return storage.stream()
                .filter(t -> t.getDueDate().equals(date))
                .toList();
    }

    @Override
    public List<Todo> findAllByDueDateBetween(LocalDate startDate, LocalDate endDate) {
        // TODO#9-9: 기간 검색 기능을 구현합니다.

        if (startDate == null || endDate  == null) 
            throw new InvalidSearchConditionException("검색 날짜는 null일 수 없습니다.");

        if (endDate.isBefore(startDate))
            throw new InvalidSearchConditionException("endDate는 startDate보다 빠를 수 없습니다.");
    

        return storage.stream()
                .filter(t -> !t.getDueDate().isBefore(startDate) && !t.getDueDate().isAfter(endDate))
                .toList();
    }

    @Override
    public boolean existsById(Long id) {
        // TODO#9-10: ID 존재 여부를 확인합니다.
        if(id == null)
            return false;

        for(Todo t : storage){
            if(t.getId() == id){
                return true;
            }
        }
        return false;
    }

    // TODO#10-1: ListTodoRepository 구현이 완료되었습니다. ListTodoRepositoryTest.java의 테스트 코드를 작성하고 검증하세요.
    // 검증이 완료되면 다음 단계인 Parser(TODO#11)로 넘어가세요.
}
