package com.nhnacademy.todo.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

class TodoTest {

    private Todo todo;
    private static final Long ID = 1L;
    private static final String TITLE = "Test Todo";
    private static final String DESCRIPTION = "Test Description";
    private static final LocalDate DUE_DATE = LocalDate.now();

    /**
     * @BeforeEach 는 각 테스트 메서드(@Test)가 실행되기 전에 매번 실행됩니다.
     * 테스트 실행 전 공통으로 필요한 객체 생성이나 초기 설정을 수행합니다.
     * 참고: https://junit.org/junit5/docs/current/user-guide/#writing-tests-annotations
     */
    @BeforeEach
    void setUp() {
        todo = new Todo(ID, TITLE, DESCRIPTION, DUE_DATE);
    }

    /**
     * TODO#3-2: Todo 객체가 올바르게 생성되는지 테스트합니다.
     */
    @Test
    @DisplayName("생성자와 getter 메서드 테스트")
    void testConstructorAndGetters() {
        // TODO#3-2: assertEquals 등을 사용하여 필드 값이 올바른지 확인하세요.
        // 예시: assertEquals(ID, todo.getId());
        assertEquals(ID, todo.getId());
    }

    /**
     * TODO#3-3: Todo 정보 업데이트 기능을 테스트합니다.
     */
    @Test
    @DisplayName("Todo 업데이트 테스트")
    void testUpdate() {
        // TODO#3-3: update 메서드 호출 후 필드 값이 변경되었는지 확인하세요.
    }

    /**
     * TODO#3-4: 제목이 null이거나 비어있을 때 예외가 발생하는지 테스트합니다.
     */
    @Test
    @DisplayName("잘못된 제목으로 생성 시 예외 발생 테스트")
    void testConstructorWithInvalidTitle() {
        // TODO#3-4: assertThrows를 사용하여 예외 발생을 확인하세요.
        // 예시: assertThrows(IllegalArgumentException.class, () -> new Todo(ID, null, DUE_DATE));
        assertThrows(IllegalArgumentException.class, () -> new Todo(ID, null, DUE_DATE));
    }

    /**
     * TODO#3-5: ID가 0이거나 음수일 때 예외가 발생하는지 테스트합니다.
     */
    @Test
    @DisplayName("잘못된 ID로 생성 시 예외 발생 테스트")
    void testConstructorWithInvalidId() {
        // TODO#3-5: ID가 0 이하일 때 IllegalArgumentException이 발생하는지 확인하세요.
    }

    /**
     * TODO#3-6: 마감일이 현재 날짜보다 이전일 때 예외가 발생하는지 테스트합니다.
     */
    @Test
    @DisplayName("과거 날짜의 마감일로 생성 시 예외 발생 테스트")
    void testConstructorWithPastDueDate() {
        // TODO#3-6: 마감일이 오늘 이전일 때 IllegalArgumentException이 발생하는지 확인하세요.
    }

    // TODO#3-7: TodoTest 작성이 완료되었습니다. 다음 단계인 TodoValidator(TODO#4)로 넘어가세요.
}