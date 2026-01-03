package com.nhnacademy.todo.parser.impl;

import com.nhnacademy.todo.model.Todo;
import com.nhnacademy.todo.model.TodoStatus;
import com.nhnacademy.todo.parser.Parser;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class CsvTodoParser implements Parser<Todo> {

    @Override
    public List<Todo> parse(String filePath) {
        // TODO#12-1: CSV 파일을 읽어 Todo 리스트를 반환합니다.
        // BufferedReader를 사용합니다.
        // 각 줄을 parseLine 메서드를 통해 Todo 객체로 변환합니다.
        return null;
    }

    private Todo parseLine(String line) {
        // TODO#12-2: CSV 한 줄을 파싱하여 Todo 객체를 생성합니다.
        // 쉼표(,)를 기준으로 분리하되, 큰따옴표("") 내의 쉼표는 무시합니다.
        // 각 필드(id, title, status, dueDate, description)를 적절한 타입으로 변환합니다.
        // 큰따옴표로 감싸진 필드는 따옴표를 제거합니다.
        // 파싱 중 오류가 발생하면 앞서 정의한 TodoParseException(TODO#5-5)을 발생시켜보세요.
        return null;
    }

    // TODO#12-3: CsvTodoParser 구현이 완료되었습니다. 다음 단계인 CsvTodoRepository(TODO#13)로 넘어가세요.
}
