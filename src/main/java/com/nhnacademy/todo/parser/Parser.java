package com.nhnacademy.todo.parser;

import java.util.List;

/**
 * 데이터를 특정 객체 리스트로 변환하는 파서 인터페이스입니다.
 * 
 * [학습 가이드] 제네릭(Generic)과 타입 파라미터(Type Parameter):
 * 1. 제네릭이란? 
 *    - 클래스나 인터페이스에서 사용할 타입을 미리 정하지 않고, 
 *      객체를 생성하거나 구현할 때 확정하는 기법입니다.
 * 2. 타입 파라미터 (<T>):
 *    - 'T'는 임의의 타입을 의미하는 기호로, 이를 '타입 파라미터'라고 부릅니다.
 *    - 인터페이스를 구현할 때 (예: CsvTodoParser implements Parser<Todo>), 
 *      'T' 대신 실제 클래스명(Todo)을 넣어 구체적인 타입을 결정합니다.
 * 3. 장점:
 *    - 컴파일 시점에 강력한 타입 체크가 가능하여 런타임 오류를 줄일 수 있습니다.
 *    - 불필요한 타입 변환(Casting)을 없애 코드가 깔끔해집니다.
 * 
 * [참고 링크]
 * - Java Generics 공식 가이드: https://dev.java/learn/generics/
 * - Java Generics 기초 (Baeldung): https://www.baeldung.com/java-generics
 */
public interface Parser<T> {
    /**
     * TODO#11-1: 파일 경로를 받아 객체 리스트로 반환합니다.
     * @param filePath 파일 경로
     * @return 객체 리스트
     */
    List<T> parse(String filePath);

    // TODO#11-2: Parser 인터페이스 정의가 완료되었습니다. 다음 단계인 CsvTodoParser(TODO#12)로 넘어가세요.
}
