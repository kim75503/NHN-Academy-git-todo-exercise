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
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CsvTodoRepositoryTest {
    // TODO#14-1: CsvTodoRepository의 기능을 테스트합니다.

    
    private CsvTodoRepository repository;
    private File tempFile;

    /**
     * @BeforeEach 는 각 테스트가 독립적인 환경에서 실행될 수 있도록 사전 작업을 수행합니다.
     * 여기서는 임시 CSV 파일을 생성하고 기본 데이터를 작성하여 저장소를 초기화합니다.
     */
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

    /**
     * @AfterEach 는 각 테스트 메서드 실행 후에 호출되어 정리 작업을 수행합니다.
     * 테스트에서 생성한 임시 파일이나 리소스를 삭제하여 다음 테스트에 영향을 주지 않도록 합니다.
     * 참고: https://junit.org/junit5/docs/current/user-guide/#writing-tests-annotations
     */
    @AfterEach
    void tearDown() {
        if (tempFile != null && tempFile.exists()) {
            tempFile.delete();
        }
    }

    @Test
    @DisplayName("CSV 파일 로드 테스트")
    void load() {
        // TODO#14-2: CSV 파일로부터 데이터를 올바르게 로드하는지 테스트하세요.
        // 예시: List<Todo> todos = repository.findAll();
        //      assertEquals(3, todos.size());
        List<Todo> todos = repository.findAll();
        assertEquals(3, todos.size());
    }

    @Test
    @DisplayName("새로운 Todo 저장 시 파일에 동기화되는지 테스트")
    void saveSyncTest() {
        // TODO#14-3: 새로운 할 일을 저장했을 때 파일에도 반영되는지 테스트하세요.
        Todo newTodo = new Todo(4L, "새 할 일","파일 동기화 확인", LocalDate.now());
        newTodo.updateTodoStatus(TodoStatus.READY);
        repository.save(newTodo);

        CsvTodoRepository reloaded = new CsvTodoRepository(tempFile.getAbsolutePath(), new CsvTodoParser());
        List<Todo> todos = reloaded.findAll();

        assertEquals(4, todos.size());
        assertTrue(todos.stream().anyMatch(t -> t.getId() == 4L));
        
    }

    // TODO#14-4: CsvTodoRepositoryTest 작성이 완료되었습니다. 다음 단계인 IdGenerator(TODO#15)로 넘어가세요.
}
