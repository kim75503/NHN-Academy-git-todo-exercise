package com.nhnacademy.todo.model;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class TodoTest {

    private static final Logger log = LoggerFactory.getLogger(TodoTest.class);

    private Todo todo;
    private static final Long ID = 1L;
    private static final String TITLE = "Test Todo";
    private static final String DESCRIPTION = "Test Description";
    private static final LocalDate DUE_DATE = LocalDate.now();

    /**
     * 테스트 실행 전 공통 초기화
     */
    @BeforeEach
    void setUp() {
        log.debug("TodoTest setUp 시작");
        todo = new Todo(ID, TITLE, DESCRIPTION, DUE_DATE);
        log.debug("테스트용 Todo 생성 완료: {}", todo);
    }

    @Test
    @DisplayName("생성자와 getter 메서드 테스트")
    void testConstructorAndGetters() {
        log.debug("생성자 및 getter 테스트 시작");

        assertEquals(ID, todo.getId());
        assertEquals(TITLE, todo.getTitle());
        assertEquals(DESCRIPTION, todo.getDescription());
        assertEquals(DUE_DATE, todo.getDueDate());

        log.debug("생성자 및 getter 테스트 완료");
    }

    @Test
    @DisplayName("Todo 업데이트 테스트")
    void testUpdate() {
        log.debug("Todo 업데이트 테스트 시작");

        String newTitle = TITLE + " updated";
        String newDesc = DESCRIPTION + " updated";
        LocalDate newDue = DUE_DATE.plusDays(1);

        log.debug("업데이트 요청 값 - title: {}, desc: {}, due: {}", 
                  newTitle, newDesc, newDue);

        todo.update(newTitle, newDesc, newDue);

        log.debug("업데이트 후 Todo 상태: {}", todo);

        assertEquals(ID, todo.getId());
        assertEquals(newTitle, todo.getTitle());
        assertEquals(newDesc, todo.getDescription());
        assertEquals(newDue, todo.getDueDate());

        log.debug("Todo 업데이트 테스트 완료");
    }

    @Test
    @DisplayName("잘못된 제목으로 생성 시 예외 발생 테스트")
    void testConstructorWithInvalidTitle() {
        log.debug("잘못된 제목 예외 테스트 시작");

        assertThrows(IllegalArgumentException.class,
                () -> new Todo(ID, null, DUE_DATE));
        log.debug("null 제목 예외 발생 확인");

        assertThrows(IllegalArgumentException.class,
                () -> new Todo(ID, "", DUE_DATE));
        log.debug("빈 문자열 제목 예외 발생 확인");

        assertThrows(IllegalArgumentException.class,
                () -> new Todo(ID, "   ", DUE_DATE));
        log.debug("공백 제목 예외 발생 확인");

        log.debug("잘못된 제목 예외 테스트 완료");
    }

    @Test
    @DisplayName("잘못된 ID로 생성 시 예외 발생 테스트")
    void testConstructorWithInvalidId() {
        log.debug("잘못된 ID 예외 테스트 시작");

        assertThrows(IllegalArgumentException.class,
                () -> new Todo(0, TITLE, DUE_DATE));
        log.debug("ID = 0 예외 발생 확인");

        assertThrows(IllegalArgumentException.class,
                () -> new Todo(-1, TITLE, DUE_DATE));
        log.debug("ID < 0 예외 발생 확인");

        log.debug("잘못된 ID 예외 테스트 완료");
    }

    @Test
    @DisplayName("과거 날짜의 마감일로 생성 시 예외 발생 테스트")
    void testConstructorWithPastDueDate() {
        log.debug("과거 마감일 예외 테스트 시작");

        LocalDate pastDate = LocalDate.now().minusDays(1);
        log.debug("테스트용 과거 날짜: {}", pastDate);

        assertThrows(IllegalArgumentException.class,
                () -> new Todo(ID, TITLE, pastDate));

        log.debug("과거 마감일 예외 테스트 완료");
    }

    // TODO#3-7: TodoTest 작성 완료
}
