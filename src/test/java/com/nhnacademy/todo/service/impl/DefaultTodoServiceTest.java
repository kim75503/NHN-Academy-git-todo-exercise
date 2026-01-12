package com.nhnacademy.todo.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import org.mockito.Mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.MockitoAnnotations;

import com.nhnacademy.todo.exception.AlreadyInStatusException;
import com.nhnacademy.todo.exception.DuplicateIdException;
import com.nhnacademy.todo.exception.InvalidSearchConditionException;
import com.nhnacademy.todo.exception.TodoNotFoundException;
import com.nhnacademy.todo.model.Todo;
import com.nhnacademy.todo.model.TodoStatus;
import com.nhnacademy.todo.repository.TodoRepository;



@DisplayName("Todo Service 테스트")
class DefaultTodoServiceTest {
    // TODO#19-1: DefaultTodoService의 기능을 테스트합니다.
    @Mock
    private TodoRepository todoRepository;
    private DefaultTodoService todoService;

    /**
     * @BeforeEach 는 각 테스트 메서드(@Test)가 실행되기 전에 매번 실행됩니다.
     * Mock 객체를 초기화하고 테스트할 서비스를 생성하는 등 공통 준비 작업을 수행합니다.
     * 참고: https://junit.org/junit5/docs/current/user-guide/#writing-tests-annotations
     */
    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        todoService = new DefaultTodoService(todoRepository);
    }

    /**
     * [참고 링크]
     * - Mockito Series (Baeldung): https://www.baeldung.com/mockito-series
     * - Mockito Verify (Baeldung): https://www.baeldung.com/mockito-verify
     */

    @Test
    @DisplayName("Todo 등록 - 유효한 입력시 성공")
    void register_ValidTodo_Success() {
        // TODO#19-2: Mockito를 사용하여 todoRepository.save()가 호출되는지 확인하세요.
        // 예시: when(todoRepository.save(any())).thenReturn(Optional.of(new Todo(1L, "title", LocalDate.now())));
        String title = "Test Todo";
        LocalDate dueDate = LocalDate.now();
        when(todoRepository.existsById(anyLong())).thenReturn(false);
        when(todoRepository.save(any())).thenReturn(Optional.of(new Todo(1L, title, dueDate)));

        assertDoesNotThrow(() -> todoService.register(title, dueDate));
        verify(todoRepository).save(any());
    }

    @Test
    @DisplayName("전체 Todo 조회")
    void findAll_ReturnsAllTodos() {
        // TODO#19-3: 모든 할 일을 조회하는 기능을 테스트하세요.
        List<Todo> expected = List.of(
        new Todo(1L, "t1", LocalDate.now().plusDays(1)),
        new Todo(2L, "t2", LocalDate.now().plusDays(2))
    );
    when(todoRepository.findAll()).thenReturn(expected);
        
    List<Todo> result = todoService.findAll();

    assertEquals(2, result.size());
    assertEquals(expected, result);
    verify(todoRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Todo 수정 - 유효한 ID 입력시 성공")
    void updateTodo_ValidId_Success() {
        // TODO#19-4: ID가 존재할 때 Todo 정보가 수정되는지 테스트하세요.

        long id = 1L;
         Todo todo = new Todo(id, "t1", LocalDate.now().plusDays(1));
   
         when(todoRepository.findById(id)).thenReturn(Optional.of(todo));
        String newTitle = "new title";
        String newDescription = "new desc";
        LocalDate newDueDate = LocalDate.now().plusDays(5);

        todoService.updateTodo(id, newTitle, newDescription, newDueDate);

        assertEquals(newTitle, todo.getTitle());
        assertEquals(newDescription, todo.getDescription());
        assertEquals(newDueDate, todo.getDueDate());

        verify(todoRepository, times(1)).findById(id);
    }

    @Test
    @DisplayName("상태 업데이트 - 유효한 상태 입력시 성공")
    void updateStatus_ValidStatus_Success() {
        // TODO#19-5: ID가 존재할 때 상태가 변경되는지 테스트하세요.
        long id = 1L;
        Todo todo = new Todo(id, "t1", "desc", LocalDate.now().plusDays(1));
        
    
        when(todoRepository.findById(id)).thenReturn(Optional.of(todo));
        
        todoService.updateStatus(id, TodoStatus.IN_PROGRESS);


        assertEquals(TodoStatus.IN_PROGRESS, todo.getTodoStatus());
        verify(todoRepository, times(1)).findById(id);
    }

    

    @Test
    @DisplayName("Todo 등록 - 중복된 ID일 경우 예외 발생")
    void register_DuplicateId_ThrowsException() {
        // TODO#19-6: ID 중복 시 DuplicateIdException이 발생하는지 테스트하세요.
        // 예시: when(todoRepository.existsById(anyLong())).thenReturn(true);
        //      assertThrows(DuplicateIdException.class, () -> todoService.register("Test", LocalDate.now()));
        when(todoRepository.existsById(anyLong())).thenReturn(true);

        assertThrows(DuplicateIdException.class,
                () -> todoService.register("Test", LocalDate.now()));
    }

    @Test
    @DisplayName("Todo 수정 - 존재하지 않는 ID일 경우 예외 발생")
    void updateTodo_NonExistingId_ThrowsException() {
        // TODO#19-7: 존재하지 않는 ID 수정 시 TodoNotFoundException이 발생하는지 테스트하세요.


        long missingId = 2L;
        when(todoRepository.findById(missingId)).thenReturn(Optional.empty());

          String newTitle = "new title";
        String newDescription = "new desc";
        LocalDate newDueDate = LocalDate.now().plusDays(5);

        assertThrows(TodoNotFoundException.class,
            () -> todoService.updateTodo(missingId, newTitle, newDescription, newDueDate));

        verify(todoRepository, times(1)).findById(missingId);
    }

    @Test
    @DisplayName("상태 업데이트 - 존재하지 않는 ID일 경우 예외 발생")
    void updateStatus_NonExistingId_ThrowsException() {
        // TODO#19-8: 존재하지 않는 ID의 상태 변경 시 TodoNotFoundException이 발생하는지 테스트하세요.

        long missingId = 2L;
        when(todoRepository.findById(missingId)).thenReturn(Optional.empty());



        assertThrows(TodoNotFoundException.class,
            () -> todoService.updateStatus(missingId, TodoStatus.IN_PROGRESS));


        verify(todoRepository, times(1)).findById(missingId);
    }

    @Test
    @DisplayName("상태 업데이트 - 이미 같은 상태일 경우 예외 발생")
    void updateStatus_AlreadyInStatus_ThrowsException() {
    // TODO#19-9: 이미 같은 상태로 변경 시 AlreadyInStatusException이 발생하는지 테스트하세요.
    long id = 1L;
    Todo todo = new Todo(id, "t1", "desc", LocalDate.now().plusDays(1));

    todo.updateTodoStatus(TodoStatus.IN_PROGRESS);

    when(todoRepository.findById(id)).thenReturn(Optional.of(todo));

    assertThrows(AlreadyInStatusException.class,
        () -> todoService.updateStatus(id, TodoStatus.IN_PROGRESS));

    verify(todoRepository, times(1)).findById(id);
    }

    @Test
    @DisplayName("Todo 삭제 - 존재하지 않는 ID일 경우 예외 발생")
    void remove_NonExistingId_ThrowsException() {
        // TODO#19-10: 존재하지 않는 ID 삭제 시 TodoNotFoundException이 발생하는지 테스트하세요.
        long missingId = 99L;
        when(todoRepository.findById(missingId)).thenReturn(Optional.empty());

  
        assertThrows(TodoNotFoundException.class,
            () -> todoService.remove(missingId));

        verify(todoRepository, times(1)).findById(missingId);
    }

    @Test
    @DisplayName("제목으로 검색 - 빈 검색어 입력시 예외 발생")
    void searchByTitle_EmptyKeyword_ThrowsException() {
        // TODO#19-11: 빈 검색어로 검색 시 IllegalArgumentException이 발생하는지 테스트하세요.
        assertThrows(IllegalArgumentException.class,
            () -> todoService.searchByTitle(""));

    
        assertThrows(IllegalArgumentException.class,
            () -> todoService.searchByTitle("   "));
    }

    @Test
    @DisplayName("기간으로 검색 - 시작일이 종료일보다 늦을 경우 예외 발생")
    void searchByRange_InvalidDateRange_ThrowsException() {
        // TODO#19-12: 잘못된 기간 검색 시 InvalidSearchConditionException이 발생하는지 테스트하세요.
         LocalDate startDate = LocalDate.now().plusDays(5);
        LocalDate endDate = LocalDate.now();

    
        assertThrows(InvalidSearchConditionException.class,
            () -> todoService.searchByRange(startDate, endDate));
    }

    @Test
    @DisplayName("Todo 삭제 - 존재하는 ID 입력시 성공")
    void remove_ExistingId_Success() {
        // TODO#19-13: 존재하는 ID 삭제 성공 케이스를 테스트하세요.
        long id = 1L;
    Todo todo = new Todo(id, "t1", "desc", LocalDate.now().plusDays(1));

    when(todoRepository.findById(id)).thenReturn(Optional.of(todo));

    
    todoService.remove(id);

    
    verify(todoRepository, times(1)).findById(id);
    verify(todoRepository, times(1)).deleteById(id);
    }

    @Test
    @DisplayName("제목으로 검색 - 유효한 키워드 입력시 일치하는 Todo 반환")
    void searchByTitle_ValidKeyword_ReturnsMatchingTodos() {
        // TODO#19-14: 제목 키워드 검색 성공 케이스를 테스트하세요.
        String keyword = "study";

    List<Todo> expected = List.of(
        new Todo(1L, "Java study", "desc1", LocalDate.now().plusDays(1)),
        new Todo(2L, "Spring study", "desc2", LocalDate.now().plusDays(2))
    );

    when(todoRepository.findAllByTitleContains(keyword)).thenReturn(expected);


    List<Todo> result = todoService.searchByTitle(keyword);


    assertEquals(expected.size(), result.size());
    assertEquals(expected, result);
    verify(todoRepository, times(1)).findAllByTitleContains(keyword);
    }

    @Test
    @DisplayName("날짜로 검색 - 유효한 날짜 입력시 일치하는 Todo 반환")
    void searchByDate_ValidDate_ReturnsMatchingTodos() {
        // TODO#19-15: 날짜 검색 성공 케이스를 테스트하세요.
         LocalDate date = LocalDate.now().plusDays(1);

    List<Todo> expected = List.of(
        new Todo(1L, "t1", "desc1", date),
        new Todo(2L, "t2", "desc2", date)
    );

    when(todoRepository.findAllByDueDate(date)).thenReturn(expected);


    List<Todo> result = todoService.searchByDate(date);


    assertEquals(expected.size(), result.size());
    assertEquals(expected, result);
    verify(todoRepository, times(1)).findAllByDueDate(date);
    }

    @Test
    @DisplayName("Todo 등록 - 마감일이 오늘 이전일 경우 예외 발생")
    void register_PastDueDate_ThrowsException() {
        // TODO#19-16: 등록 시 마감일이 과거일 경우 IllegalArgumentException이 발생하는지 테스트하세요.
        LocalDate pastDate = LocalDate.now().minusDays(1);

    assertThrows(IllegalArgumentException.class,
        () -> todoService.register("Past Todo", pastDate));
    }

    @Test
    @DisplayName("Todo 수정 - 제목이 비어있을 경우 예외 발생")
    void updateTodo_EmptyTitle_ThrowsException() {
        // TODO#19-17: 수정 시 제목이 공백이거나 비어있을 경우 IllegalArgumentException이 발생하는지 테스트하세요.
        long id = 1L;
    Todo todo = new Todo(id, "old title", "desc", LocalDate.now().plusDays(1));

    when(todoRepository.findById(id)).thenReturn(Optional.of(todo));


    assertThrows(IllegalArgumentException.class,
        () -> todoService.updateTodo(id, "", "new desc", LocalDate.now().plusDays(3)));


    assertThrows(IllegalArgumentException.class,
        () -> todoService.updateTodo(id, "   ", "new desc", LocalDate.now().plusDays(3)));

    verify(todoRepository, times(2)).findById(id);
    }

    // TODO#19-18: 모든 테스트가 완료되었습니다. 마지막 단계인 빌드 설정(TODO#20, pom.xml)으로 넘어가세요.
}