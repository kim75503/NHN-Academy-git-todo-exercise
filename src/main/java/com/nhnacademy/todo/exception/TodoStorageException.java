package com.nhnacademy.todo.exception;

import java.io.IOException;

/**
 * [학습 가이드] Checked Exception 구현하기
 *
 * 지금까지 만든 예외들은 모두 RuntimeException을 상속받은 Unchecked Exception이었습니다.
 * 이번에는 Exception 클래스를 직접 상속받는 'Checked Exception'을 만들어봅니다.
 *
 * Checked Exception은:
 * 1. 컴파일러가 예외 처리를 강제합니다. (try-catch 또는 throws)
 * 2. 주로 호출하는 쪽에서 예외 상황을 복구할 수 있거나, 반드시 인지해야 하는 경우에 사용합니다.
 * 3. 파일 시스템 오류, 네트워크 오류 등 외부 환경에 의한 예외에 자주 사용됩니다.
 */
public class TodoStorageException extends Exception{
    // TODO#5-6: 파일 저장소 작업 중 발생하는 예외를 Checked Exception으로 구현하세요.
    // 1. Exception 클래스를 상속받으세요.
    // 2. 생성자에서 오류 메시지(message)와 원인이 되는 예외(cause, 예: IOException)를 받아 부모 클래스에 전달하세요.
    public TodoStorageException(String message, IOException cause){
        super(message, cause);
    }
    

    // TODO#5-7: 모든 예외 클래스 구현이 완료되었습니다. 다음 단계인 TodoRepository 인터페이스 정의(TODO#6)로 넘어가세요.
}
