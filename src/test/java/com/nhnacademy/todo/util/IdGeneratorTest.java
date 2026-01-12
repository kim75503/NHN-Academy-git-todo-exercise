package com.nhnacademy.todo.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class IdGeneratorTest {
    // TODO#16-1: IdGenerator의 기능을 테스트합니다.

    /**
     * @BeforeEach 는 각 테스트 전에 실행됩니다.
     * IdGenerator가 static 상태를 가지므로 필요한 경우 초기화 로직을 고려해야 할 수도 있습니다.
     * (현재 IdGenerator는 초기화 메서드를 제공하지 않으므로 구현에 따라 달라질 수 있습니다.)
     */
    @BeforeEach
    void setUp() {
    }

    @Test
    @DisplayName("ID 생성 테스트 - 호출 시마다 값이 증가해야 함")
    void increaseAndGet_Success() {
        // TODO#16-2: increaseAndGet()을 여러 번 호출했을 때 값이 1씩 증가하는지 테스트하세요.
        // 예시: long id1 = IdGenerator.increaseAndGet();
        //      long id2 = IdGenerator.increaseAndGet();
        //      assertEquals(id1 + 1, id2);
        long id1 = IdGenerator.increaseAndGet();
        long id2 = IdGenerator.increaseAndGet();
        assertEquals(id1 + 1, id2);
    }

    @Test
    @DisplayName("ID 반복 생성 테스트 - 여러 번 호출해도 중복이 없어야 함")
    void increaseAndGet_MultipleCalls() {
        // TODO#16-3: 반복문(for)을 사용하여 increaseAndGet()을 100번 호출하고,
        // 생성된 ID들이 중복되지 않고 순차적으로 증가하는지 확인하세요.
        // 아직 스레드(Thread)를 배우지 않았으므로, 하나의 흐름(싱글 스레드)에서 검증합니다.
        long id = 0;
        for(int i = 0 ; i <100; i++){
            long current = IdGenerator.increaseAndGet();   
            assertEquals(id + 1, current); // 순차 증가 검증
            id = current;
        }

        assertEquals(id, 100);
    }

    // TODO#16-4: IdGeneratorTest 작성이 완료되었습니다. 다음 단계인 TodoService 인터페이스 정의(TODO#17)로 넘어가세요.
}
