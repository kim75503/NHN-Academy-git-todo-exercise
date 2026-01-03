package com.nhnacademy.todo.model;

import com.nhnacademy.todo.validation.TodoValidator;

import java.time.LocalDate;

public class Todo {
    // TODO#2-1: 필드를 정의합니다.
    // id(번호), title(제목), todoStatus(상태), dueDate(마감일), description(설명)
    private final long id;
    private String title;
    private TodoStatus todoStatus;
    private LocalDate dueDate;
    private String description;

    // TODO#2-2: 생성자를 정의합니다.
    // 객체가 만들어질 때 반드시 제목과 날짜가 올바른지 검사해야 합니다. (TodoValidator 활용)
    // 처음 등록되는 Todo는 항상 READY(또는 IN_PROGRESS) 상태여야 합니다.
    public Todo(long id, String title, LocalDate dueDate) {
        // TODO#2-2-1: 필드 초기화 및 유효성 검사 로직을 작성하세요.
        this(id, title, null, dueDate);
    }

    public Todo(long id, String title, String description, LocalDate dueDate) {
        // TODO#2-2-2: 필드 초기화 및 유효성 검사 로직을 작성하세요.
        this.id = 0; // 임시 초기화
    }

    // TODO#2-3: Getter 메서드들을 작성합니다.
    public long getId() {
        // TODO#2-3-1: id를 반환하세요.
        return 0;
    }

    public String getTitle() {
        // TODO#2-3-2: title을 반환하세요.
        return null;
    }

    public TodoStatus getTodoStatus() {
        // TODO#2-3-3: todoStatus를 반환하세요.
        return null;
    }

    public LocalDate getDueDate() {
        // TODO#2-3-4: dueDate를 반환하세요.
        return null;
    }
    
    public String getDescription() {
        // TODO#2-3-5: description을 반환하세요.
        return null;
    }

    // TODO#2-4: 수정 메서드를 작성합니다.
    // 제목, 설명, 마감일을 수정할 수 있습니다. 수정 시 유효성 검사를 수행합니다.
    public void update(String title, String description, LocalDate dueDate) {
        // TODO#2-4: 유효성 검사 후 필드를 업데이트하세요.
    }

    // TODO#2-5: 상태 변경 메서드를 작성합니다.
    public void updateTodoStatus(TodoStatus todoStatus) {
        // TODO#2-5: 상태를 변경하는 로직을 작성하세요.
    }

    // TODO#3-1: Todo 구현이 완료되었습니다. TodoTest.java의 테스트 코드를 작성하고 검증하세요.
    // 검증이 완료되면 다음 단계인 TodoValidator(TODO#4)로 넘어가세요.
}
