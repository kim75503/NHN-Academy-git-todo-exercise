package com.nhnacademy.todo.model;

import com.nhnacademy.todo.validation.TodoValidator;

import java.time.LocalDate;

public class Todo {

    private final long id;
    private String title;
    private TodoStatus todoStatus;
    private LocalDate dueDate;
    private String description;

    public Todo(long id, String title, LocalDate dueDate) {
       this(id, title, false, dueDate,null);
    }

    public Todo(long id, String title, String description, LocalDate dueDate) {
        this(id,title,false,dueDate,description);
    }

    public Todo(long id, String title, boolean done, LocalDate dueDate, String description) {
        TodoValidator.validateFields(id, title, dueDate);

        this.id = id;
        this.title = title;
        this.todoStatus=TodoStatus.READY;
        this.dueDate = dueDate;
        this.description = description;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public TodoStatus isDone() {
        return todoStatus;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }
    
    public String getDescription() {
        return description;
    }

    public TodoStatus getTodoStatus() {
        return todoStatus;
    }



    public void update(String title, String description, LocalDate dueDate) {
        TodoValidator.validateUpdateFields(title, dueDate);

        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
    }

    public void updateTodoStatus(TodoStatus todoStatus) {
        this.todoStatus = todoStatus;
    }



}
