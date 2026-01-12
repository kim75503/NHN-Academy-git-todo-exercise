package com.nhnacademy.todo.exception;

/**
 * [학습 가이드] Checked vs Unchecked
 * 만약 이 예외가 반드시 복구되어야 하거나 호출자에게 명시적으로 예외 처리를 알리고 싶다면
 * 'Checked Exception'인 Exception 클래스를 상속받을 수 있습니다.
 * 하지만 프로그램 실행 중 논리적인 오류(검색 조건 오류 등)라면 'Unchecked Exception'으로
 * 구현하는 것이 일반적입니다.
 */
public class InvalidSearchConditionException extends RuntimeException{
    // TODO#5-3: 검색 조건이 유효하지 않을 때 발생하는 예외를 구현하세요.
    // 적절한 부모 예외 클래스를 선택하여 상속받으세요.
    // 생성자에서 메시지를 받아 설정하세요.
    public InvalidSearchConditionException(String message){
        super(message);
    }
}
