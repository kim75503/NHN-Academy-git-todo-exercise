package com.nhnacademy.todo.repository.impl;

import com.nhnacademy.todo.model.Todo;
import com.nhnacademy.todo.model.TodoStatus;
import com.nhnacademy.todo.parser.impl.CsvTodoParser;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CsvTodoRepositoryTest {

    private CsvTodoRepository repository;
    private File tempFile;

    @BeforeEach
    void setUp() throws IOException {
        tempFile = File.createTempFile("todo", ".csv");
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        LocalDate dayAfterTomorrow = LocalDate.now().plusDays(2);
        LocalDate nextWeek = LocalDate.now().plusWeeks(1);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write(String.format("1, 과제하기, READY, %s, 자바 과제 제출하기\n", tomorrow));
            writer.write(String.format("2, 운동하기, IN_PROGRESS, %s, 헬스장 가기\n", dayAfterTomorrow));
            writer.write(String.format("3, 독서하기, COMPLETED, %s, 객체지향의 사실과 오해\n", nextWeek));
        }
        repository = new CsvTodoRepository(tempFile.getAbsolutePath(), new CsvTodoParser());
    }

    @AfterEach
    void tearDown() {
        if (tempFile != null && tempFile.exists()) {
            tempFile.delete();
        }
    }

    @Test
    @DisplayName("CSV 파일 로드 테스트")
    void load() {
        List<Todo> todos = repository.findAll();

        assertEquals(3, todos.size());

        Todo todo1 = repository.findById(1L).orElseThrow();
        assertEquals("과제하기", todo1.getTitle());
        assertEquals(TodoStatus.READY, todo1.getTodoStatus());
        assertEquals(LocalDate.now().plusDays(1), todo1.getDueDate());
        assertEquals("자바 과제 제출하기", todo1.getDescription());

        Todo todo2 = repository.findById(2L).orElseThrow();
        assertEquals("운동하기", todo2.getTitle());
        assertEquals(TodoStatus.IN_PROGRESS, todo2.getTodoStatus());

        Todo todo3 = repository.findById(3L).orElseThrow();
        assertEquals("독서하기", todo3.getTitle());
        assertEquals(TodoStatus.COMPLETED, todo3.getTodoStatus());
    }

    @Test
    @DisplayName("새로운 Todo 저장 시 파일에 동기화되는지 테스트")
    void saveSyncTest() {
        Todo newTodo = new Todo(4L, "테스트", "설명", LocalDate.now());
        repository.save(newTodo);

        CsvTodoRepository newRepo = new CsvTodoRepository(tempFile.getAbsolutePath(), new CsvTodoParser());
        assertEquals(4, newRepo.findAll().size());
        assertEquals("테스트", newRepo.findById(4L).get().getTitle());
    }
}
