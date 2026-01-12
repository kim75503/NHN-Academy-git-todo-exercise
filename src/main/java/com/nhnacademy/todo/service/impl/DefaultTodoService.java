package com.nhnacademy.todo.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.nhnacademy.todo.exception.DuplicateIdException;
import com.nhnacademy.todo.exception.InvalidSearchConditionException;
import com.nhnacademy.todo.exception.TodoNotFoundException;
import com.nhnacademy.todo.model.Todo;
import com.nhnacademy.todo.model.TodoStatus;
import com.nhnacademy.todo.repository.TodoRepository;
import com.nhnacademy.todo.service.TodoService;
import com.nhnacademy.todo.util.IdGenerator;

public class DefaultTodoService implements TodoService {
    // TODO#18-1: SLF4J Logger를 선언하세요.
    private static final Logger log = LoggerFactory.getLogger(DefaultTodoService.class);

    /**
     * TodoRepository 인터페이스에 의존합니다.
     * 특정 구현체(MapTodoRepository 등)에 직접 의존하지 않으므로 '약한 결합(Loose Coupling)'이 달성됩니다.
     * 생성자를 통해 외부에서 구현체를 주입(Dependency Injection)받음으로써 유연한 구조를 가집니다.
     */
    private final TodoRepository todoRepository;

    public DefaultTodoService(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @Override
    public void register(String title, LocalDate dueDate) {
        // TODO#18-2: 할 일을 등록합니다.
        // IdGenerator.increaseAndGet()을 사용하여 고유 ID를 생성합니다.
        // 생성된 ID가 이미 저장소에 존재하는지 확인(existsById)하고, 존재하면 DuplicateIdException을 발생시킵니다.
        // 새로운 Todo 객체를 생성하고 저장소에 저장합니다.
        log.info("Registering todo with title: {}, dueDate: {}", title, dueDate);
        long id = IdGenerator.increaseAndGet();   
        if(todoRepository.existsById(id)){
            throw new DuplicateIdException(id);
        }
        
        todoRepository.save(new Todo(id, title, dueDate));
        
        
        // TODO#18-2-1: 로깅 예시를 참고하여 등록 시작을 알리는 로그를 남겨보세요.
        // 예시: log.info("Registering todo with title: {}, dueDate: {}", title, dueDate);
        // 참고(Baeldung): https://www.baeldung.com/slf4j-with-logback
    }

    @Override
    public void register(String title, String description, LocalDate dueDate) {
        // TODO#18-3: 설명이 포함된 할 일을 등록합니다.
        // 로깅을 활용하여 어떤 데이터가 들어오는지 확인하는 로그를 작성해보세요.
        log.info("Registering todo with title: {}, description: {}, dueDate: {}", title, description,dueDate);
        long id = IdGenerator.increaseAndGet();   
        if(todoRepository.existsById(id)){
            throw new DuplicateIdException(id);
        }
        
        todoRepository.save(new Todo(id, title,description, dueDate));
    }

    @Override
    public List<Todo> findAll() {
        // TODO#18-4: 모든 할 일을 조회합니다.
        return todoRepository.findAll();
    }

    @Override
    public void updateTodo(Long id, String title, String description, LocalDate dueDate) {
        // TODO#18-5: 할 일 정보를 수정합니다.
        // todoRepository.findById(id)를 사용하여 객체를 가져옵니다.
        // [Optional 활용 포인트]
        // - if (todo == null) 대신 orElseThrow()를 사용하면 한 줄로 "값 가져오기 + 예외 처리"가 가능합니다.
        // - 이를 통해 비즈니스 로직에 더 집중할 수 있고 코드가 선언적으로 변합니다.
        // - 참고: https://www.baeldung.com/java-optional-or-else-vs-or-else-get
        // 이 때 Optional의 orElseThrow()를 사용하여 ID가 없으면 TodoNotFoundException을 발생시키세요.
       Todo todo = todoRepository.findById(id)
                        .orElseThrow(() -> new TodoNotFoundException(id));

       todo.update(title, description, dueDate);

    }

    @Override
    public void updateStatus(Long id, TodoStatus todoStatus) {
        // TODO#18-6: 할 일의 상태를 변경합니다.
        // [Optional 활용 포인트]
        // - ifPresent()를 활용하면 값이 있을 때만 특정 로직을 수행하도록 작성할 수 있습니다.
        // - 하지만 여기서는 수정 실패(ID 없음) 시 예외를 던져야 하므로 orElseThrow()가 더 적합합니다.
        // findById(id)로 가져온 Optional 객체에서 orElseThrow()를 활용해 예외를 처리하세요.
        // 이미 해당 상태라면 AlreadyInStatusException을 발생시킵니다.
        Todo todo = todoRepository.findById(id)
            .orElseThrow(() -> new TodoNotFoundException(id));

    todo.updateTodoStatus(todoStatus); // AlreadyInStatusException 그대로 전파
}

    @Override
    public void remove(Long id) {
        // TODO#18-7: 할 일을 삭제합니다.
        // existsById(id)로 확인하거나, findById(id)의 Optional을 활용할 수 있습니다.
        // ID가 없으면 TodoNotFoundException을 발생시킵니다.
         Todo todo = todoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException(id));

        todoRepository.deleteById(todo.getId());
    }

    @Override
    public List<Todo> searchByTitle(String keyword) {
        // TODO#18-8: 제목으로 검색합니다.
        // 검색어가 비어있으면 IllegalArgumentException을 발생시킵니다.
        if(keyword == null || keyword.isBlank()){
            throw new IllegalArgumentException("검색어는 비어 있을 수 없습니다.");
        }
        
        return todoRepository.findAllByTitleContains(keyword);
    }

    @Override
    public List<Todo> searchByDate(LocalDate date) {
        // TODO#18-9: 날짜로 검색합니다.
         if(date == null){
            throw new IllegalArgumentException("날짜는 비어 있을 수 없습니다.");
        }
        return todoRepository.findAllByDueDate(date);
    }

    @Override
    public List<Todo> searchByRange(LocalDate startDate, LocalDate endDate) {
        // TODO#18-10: 기간으로 검색합니다.
        // 시작일이 종료일보다 늦으면 InvalidSearchConditionException을 발생시킵니다.
        if(startDate == null || endDate == null){
            throw new InvalidSearchConditionException("날짜는 비어 있을 수 없습니다.");
        }
        if(startDate.isAfter(endDate)){
            throw new InvalidSearchConditionException("시작일이 종료일보다 늦을 수 없습니다.");

        }
        return todoRepository.findAllByDueDateBetween(startDate, endDate);
    }

    // TODO#19-1: DefaultTodoService 구현이 완료되었습니다. DefaultTodoServiceTest.java의 테스트 코드를 작성하고 검증하세요.
}
