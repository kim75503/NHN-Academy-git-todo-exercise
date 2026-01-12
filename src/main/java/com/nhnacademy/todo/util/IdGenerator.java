package com.nhnacademy.todo.util;

import java.util.concurrent.atomic.AtomicLong;

public class IdGenerator {
    // TODO#15-1: 순차적인 ID 생성을 위한 카운터 변수를 정의합니다.
    // 여러 스레드에서 안전하게 접근할 수 있어야 합니다.
    private static final AtomicLong counter = new AtomicLong(0);
    public static long increaseAndGet() {
        // TODO#15-2: 카운터 값을 1 증가시키고 반환하는 로직을 작성하세요.
        // 동시성 문제를 해결하기 위해 synchronized 또는 AtomicLong 사용을 고려하세요.
        return counter.incrementAndGet();
    }

    // TODO#15-3: IdGenerator 구현이 완료되었습니다. 다음 단계인 IdGeneratorTest(TODO#16)로 넘어가서 검증하세요.
}
