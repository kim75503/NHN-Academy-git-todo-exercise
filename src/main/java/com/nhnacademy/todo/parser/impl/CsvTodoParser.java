package com.nhnacademy.todo.parser.impl;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import com.nhnacademy.todo.exception.TodoParseException;
import com.nhnacademy.todo.model.Todo;
import com.nhnacademy.todo.model.TodoStatus;
import com.nhnacademy.todo.parser.Parser;

public class CsvTodoParser implements Parser<Todo> {

    private static final DateTimeFormatter DATE_FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd");


    @Override
    public List<Todo> parse(String filePath) {
        // TODO#12-1: CSV 파일을 읽어 Todo 리스트를 반환합니다.
        // BufferedReader를 사용합니다.
        // 각 줄을 parseLine 메서드를 통해 Todo 객체로 변환합니다.
        List<Todo> todos = new ArrayList<>();

        try(BufferedReader br = new BufferedReader(new FileReader(filePath))){
            String line;

            boolean firstLine = true;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) {
                    continue;
                }

                if (firstLine) {
                    firstLine = false;
                    String trimmed = line.trim().toLowerCase();
                    if (trimmed.startsWith("id,") || trimmed.equals("id")) {
                        continue;
                    }
                }
                todos.add(parseLine(line));
            }

            return todos;
        }catch (IOException e) {
            throw new TodoParseException("CSV 파일을 읽는 중 오류가 발생했습니다: " + filePath, e);
            }

    }

        // TODO#12-2: CSV 한 줄을 파싱하여 Todo 객체를 생성합니다.
        // 쉼표(,)를 기준으로 분리하되, 큰따옴표("") 내의 쉼표는 무시합니다.
        // 각 필드(id, title, status, dueDate, description)를 적절한 타입으로 변환합니다.
        // 큰따옴표로 감싸진 필드는 따옴표를 제거합니다.
        // 파싱 중 오류가 발생하면 앞서 정의한 TodoParseException(TODO#5-5)을 발생시켜보세요.
        

        
        private Todo parseLine(String line){
            try{
                List<String> fields = new ArrayList<>();

                StringBuilder sb = new StringBuilder();
                boolean inQuotes = false;

                for(int i = 0; i < line.length(); i++){
                    char c = line.charAt(i);

                    if (c == '"') {
                       inQuotes = !inQuotes;
                        continue;
                    }

                    if(c == ',' && !inQuotes){
                        fields.add(sb.toString());
                        sb.setLength(0);
                    }else{
                        sb.append(c);
                    }
                }
                fields.add(sb.toString());

                if(fields.size() <5)
                    throw new IllegalArgumentException("필드 개수 부족: " + fields.size());

                long id = Long.parseLong(fields.get(0).trim());
                String title = fields.get(1).trim();

                TodoStatus status = TodoStatus.valueOf(fields.get(2).trim());

                LocalDate dueDate = LocalDate.parse(fields.get(3).trim(), DATE_FMT);
                String description = fields.get(4).trim();
                Todo todo = new Todo(id, title, description,dueDate);
                if (todo.getTodoStatus() != status) {
                    todo.updateTodoStatus(status);
                }

                return todo;
            
            }catch(Exception e){
            throw new TodoParseException("CSV 파싱 실패: "+ line, e);
            }


     // TODO#12-3: CsvTodoParser 구현이 완료되었습니다. 다음 단계인 CsvTodoRepository(TODO#13)로 넘어가세요.
    }
}