package com.nhnacademy.todo.exception;

/**
 * [학습 가이드] Exception 설계:
 * 이 예외는 RuntimeException을 상속받고 있습니다. 
 * RuntimeException은 'Unchecked Exception'으로 분류되어, 호출하는 쪽에서 
 * 강제로 try-catch를 하지 않아도 됩니다. 
 * 비즈니스 로직에서 발생하는 예외를 Unchecked로 설계하면 계층 간 예외 전파가 자유롭고 코드가 간결해집니다.
 */
public class DuplicateIdException extends RuntimeException {
    // TODO#5-2: 중복된 ID가 존재할 때 발생하는 예외를 구현하세요.
    // 생성자에서 중복된 ID를 받아 적절한 메시지를 부모 클래스(super)에 전달하세요.
    public DuplicateIdException(long id){
        super("중복된 ID가 존재합니다: " + id);
    }
}
