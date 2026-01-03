package com.nhnacademy.todo.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.nhnacademy.todo.exception.AlreadyInStatusException;
import com.nhnacademy.todo.exception.DuplicateIdException;
import com.nhnacademy.todo.exception.InvalidSearchConditionException;
import com.nhnacademy.todo.exception.TodoNotFoundException;
import com.nhnacademy.todo.model.Todo;
import com.nhnacademy.todo.model.TodoStatus;
import com.nhnacademy.todo.repository.TodoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;



@DisplayName("Todo Service 테스트")
class DefaultTodoServiceTest {
    @Mock
    private TodoRepository todoRepository;
    private DefaultTodoService todoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        todoService = new DefaultTodoService(todoRepository);
    }

    @Test
    @DisplayName("Todo 등록 - 유효한 입력시 성공")
    void register_ValidTodo_Success() {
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
        List<Todo> expectedTodos = Arrays.asList(
                new Todo(1L, "Todo 1", LocalDate.now()),
                new Todo(2L, "Todo 2", LocalDate.now())
        );
        when(todoRepository.findAll()).thenReturn(expectedTodos);

        List<Todo> actualTodos = todoService.findAll();
        assertEquals(expectedTodos, actualTodos);
    }

    @Test
    @DisplayName("Todo 수정 - 유효한 ID 입력시 성공")
    void updateTodo_ValidId_Success() {
        Long id = 1L;
        Todo existingTodo = new Todo(id, "Old Title", LocalDate.now());
        when(todoRepository.findById(id)).thenReturn(Optional.of(existingTodo));
        when(todoRepository.update(eq(id), any())).thenReturn(true);

        assertDoesNotThrow(() ->
                todoService.updateTodo(id, "New Title", "New Description", LocalDate.now()));
        verify(todoRepository).update(eq(id), any());
    }

    @Test
    @DisplayName("상태 업데이트 - 유효한 상태 입력시 성공")
    void updateStatus_ValidStatus_Success() {
        Long id = 1L;
        Todo todo = new Todo(id, "Test", LocalDate.now());
        when(todoRepository.findById(id)).thenReturn(Optional.of(todo));
        when(todoRepository.update(eq(id), any())).thenReturn(true);

        assertDoesNotThrow(() -> todoService.updateStatus(id, TodoStatus.COMPLETED));
        verify(todoRepository).update(eq(id), any());
    }

    @Test
    @DisplayName("Todo 등록 - 중복된 ID일 경우 예외 발생")
    void register_DuplicateId_ThrowsException() {
        when(todoRepository.existsById(anyLong())).thenReturn(true);

        assertThrows(DuplicateIdException.class,
                () -> todoService.register("Test", LocalDate.now()));
    }

    @Test
    @DisplayName("Todo 수정 - 존재하지 않는 ID일 경우 예외 발생")
    void updateTodo_NonExistingId_ThrowsException() {
        Long id = 999L;
        when(todoRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(TodoNotFoundException.class,
                () -> todoService.updateTodo(id, "Title", "Desc", LocalDate.now()));
    }

    @Test
    @DisplayName("상태 업데이트 - 존재하지 않는 ID일 경우 예외 발생")
    void updateStatus_NonExistingId_ThrowsException() {
        Long id = 999L;
        when(todoRepository.findById(id)).thenReturn(Optional.empty());

        assertThrows(TodoNotFoundException.class,
                () -> todoService.updateStatus(id, TodoStatus.COMPLETED));
    }

    @Test
    @DisplayName("상태 업데이트 - 이미 같은 상태일 경우 예외 발생")
    void updateStatus_AlreadyInStatus_ThrowsException() {
        Long id = 1L;
        Todo todo = new Todo(id, "Test", LocalDate.now());
        todo.updateTodoStatus(TodoStatus.COMPLETED);
        when(todoRepository.findById(id)).thenReturn(Optional.of(todo));

        assertThrows(AlreadyInStatusException.class,
                () -> todoService.updateStatus(id, TodoStatus.COMPLETED));
    }

    @Test
    @DisplayName("Todo 삭제 - 존재하지 않는 ID일 경우 예외 발생")
    void remove_NonExistingId_ThrowsException() {
        Long id = 999L;
        when(todoRepository.existsById(id)).thenReturn(false);

        assertThrows(TodoNotFoundException.class, () -> todoService.remove(id));
    }

    @Test
    @DisplayName("제목으로 검색 - 빈 검색어 입력시 예외 발생")
    void searchByTitle_EmptyKeyword_ThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> todoService.searchByTitle(""));
        assertThrows(IllegalArgumentException.class, () -> todoService.searchByTitle(null));
    }

    @Test
    @DisplayName("기간으로 검색 - 시작일이 종료일보다 늦을 경우 예외 발생")
    void searchByRange_InvalidDateRange_ThrowsException() {
        LocalDate startDate = LocalDate.now().plusDays(1);
        LocalDate endDate = LocalDate.now();

        assertThrows(InvalidSearchConditionException.class,
                () -> todoService.searchByRange(startDate, endDate));
    }

    @Test
    @DisplayName("Todo 삭제 - 존재하는 ID 입력시 성공")
    void remove_ExistingId_Success() {
        Long id = 1L;
        when(todoRepository.existsById(id)).thenReturn(true);
        when(todoRepository.deleteById(id)).thenReturn(true);

        assertDoesNotThrow(() -> todoService.remove(id));
        verify(todoRepository).deleteById(id);
    }

    @Test
    @DisplayName("제목으로 검색 - 유효한 키워드 입력시 일치하는 Todo 반환")
    void searchByTitle_ValidKeyword_ReturnsMatchingTodos() {
        String keyword = "Test";
        List<Todo> expectedTodos = Arrays.asList(
                new Todo(1L, "Test Todo", LocalDate.now())
        );
        when(todoRepository.findAllByTitleContains(keyword)).thenReturn(expectedTodos);

        List<Todo> actualTodos = todoService.searchByTitle(keyword);
        assertEquals(expectedTodos, actualTodos);
    }

    @Test
    @DisplayName("날짜로 검색 - 유효한 날짜 입력시 일치하는 Todo 반환")
    void searchByDate_ValidDate_ReturnsMatchingTodos() {
        LocalDate date = LocalDate.now();
        List<Todo> expectedTodos = Arrays.asList(
                new Todo(1L, "Todo", date)
        );
        when(todoRepository.findAllByDueDate(date)).thenReturn(expectedTodos);

        List<Todo> actualTodos = todoService.searchByDate(date);
        assertEquals(expectedTodos, actualTodos);
    }
}