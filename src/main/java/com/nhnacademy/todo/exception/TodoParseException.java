package com.nhnacademy.todo.exception;

/**
 * [학습 가이드] Custom Exception 추가 실습
 * 
 * 지금까지 정의된 예외들 외에, 새로운 상황에 대한 예외를 직접 정의해봅시다.
 * 이 예외는 CSV 파일 파싱 중 데이터 형식이 잘못되었을 때 발생시킬 예정입니다.
 */
public class TodoParseException extends RuntimeException{
    // TODO#5-5: CSV 파싱 실패 시 발생하는 예외를 직접 구현하세요.
    // 1. RuntimeException 또는 Exception 중 적절한 것을 상속받으세요.
    // 2. 오류 메시지와 발생 원인(Throwable cause)을 함께 저장할 수 있는 생성자를 만들어보세요.
    public TodoParseException(String message, Throwable cause) {
        super(message,cause);
    }

    // TODO#5-6: 다음 단계인 TodoStorageException(TODO#5-6)으로 넘어가세요.
}
