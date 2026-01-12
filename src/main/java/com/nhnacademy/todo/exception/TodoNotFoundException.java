package com.nhnacademy.todo.exception;

/**
 * [학습 가이드] RuntimeException 상속 (Unchecked Exception)
 * TodoNotFoundException 처럼 조회 결과가 없을 때 발생하는 예외는
 * 예외가 발생했을 때 상위 계층에서 공통으로 처리하기 쉽도록
 * RuntimeException을 상속받아 구현하는 경우가 많습니다.
 */
public class TodoNotFoundException extends RuntimeException{
    // TODO#5-4: 할 일을 찾을 수 없을 때 발생하는 예외를 구현하세요.
    // 생성자에서 찾지 못한 ID를 받아 적절한 메시지를 설정하세요.
    public TodoNotFoundException(long id){
    super("할 일을 찾을 수 없습니다: " + id);
    }

    // TODO#5-5: 다음 단계인 TodoParseException(TODO#5-5)으로 넘어가세요.
}
