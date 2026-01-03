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
        List<Todo> todoList = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                Todo todo = parseLine(line);
                if (todo != null) {
                    todoList.add(todo);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("CSV 파일을 읽는 중 오류가 발생했습니다: " + filePath, e);
        }
        return todoList;
    }

    private Todo parseLine(String line) {
        // CSV 파싱 (따옴표 내 쉼표 무시)
        String[] parts = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
        if (parts.length < 4) {
            return null;
        }

        try {
            long id = Long.parseLong(parts[0].trim());
            String title = parts[1].trim();
            // 따옴표 제거 (예: "우유, 계란, 사과 구매" -> 우유, 계란, 사과 구매)
            if (title.startsWith("\"") && title.endsWith("\"")) {
                title = title.substring(1, title.length() - 1);
            }
            
            TodoStatus status = TodoStatus.fromString(parts[2].trim());
            LocalDate dueDate = LocalDate.parse(parts[3].trim(), DateTimeFormatter.ISO_LOCAL_DATE);
            String description = parts.length > 4 ? parts[4].trim() : null;
            if (description != null && description.startsWith("\"") && description.endsWith("\"")) {
                description = description.substring(1, description.length() - 1);
            }

            Todo todo = new Todo(id, title, description, dueDate);
            todo.updateTodoStatus(status);
            return todo;
        } catch (Exception e) {
            return null;
        }
    }
}
