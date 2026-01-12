package com.nhnacademy.todo.exception;

import com.nhnacademy.todo.model.TodoStatus;

/**
 * [학습 가이드] Java의 예외 처리: Checked Exception vs Unchecked Exception
 *
 * 1. Checked Exception (예: Exception 상속):
 *    - 컴파일 시점에 예외 처리를 강제합니다.
 *    - 반드시 try-catch로 잡거나 throws로 선언해야 합니다.
 *    - 주로 외부 리소스(파일, 네트워크 등) 사용 시 발생합니다.
 *
 * 2. Unchecked Exception (예: RuntimeException 상속):
 *    - 실행 시점(Runtime)에 발생하며 컴파일 시 처리를 강제하지 않습니다.
 *    - 주로 프로그래머의 실수(NullPointer, IllegalArgument 등)로 인해 발생합니다.
 *    - 최근 Java 개발 트렌드는 비즈니스 로직 예외를 Unchecked Exception으로 정의하여 코드를 깔끔하게 유지하는 편입니다.
 *
 * [참고 링크]
 * - Java Exceptions 가이드: https://dev.java/learn/exceptions/
 * - Checked vs Unchecked Exceptions (Baeldung): https://www.baeldung.com/java-checked-unchecked-exceptions
 */
public class AlreadyInStatusException extends RuntimeException {
    // TODO#5-1: 이미 동일한 상태일 때 발생하는 예외를 구현하세요.
    // 어떤 예외(RuntimeException 등)를 상속받아야 할지 고민해보세요.
    // 생성자에서 상태(TodoStatus)를 받아 적절한 메시지를 설정하세요.   

    public AlreadyInStatusException(TodoStatus todoStatus){
        super("이미 동일한 상태 입니다: " + todoStatus);
    }
}
