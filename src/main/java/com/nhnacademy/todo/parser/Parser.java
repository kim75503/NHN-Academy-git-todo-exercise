package com.nhnacademy.todo.parser;

import java.util.List;

public interface Parser<T> {
    /**
     * TODO#11-1: 파일 경로를 받아 객체 리스트로 반환합니다.
     * @param filePath 파일 경로
     * @return 객체 리스트
     */
    List<T> parse(String filePath);

    // TODO#11-2: Parser 인터페이스 정의가 완료되었습니다. 다음 단계인 CsvTodoParser(TODO#12)로 넘어가세요.
}
