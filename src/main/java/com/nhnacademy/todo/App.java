package com.nhnacademy.todo;

import com.nhnacademy.todo.model.Todo;
import com.nhnacademy.todo.model.TodoStatus;
import com.nhnacademy.todo.repository.impl.MapTodoRepository;
import com.nhnacademy.todo.service.TodoService;
import com.nhnacademy.todo.service.impl.DefaultTodoService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class App {
    // TODO#0: SLF4J Logger를 선언하세요.
    // private static final Logger log = LoggerFactory.getLogger(App.class);
    private static final Logger log = LoggerFactory.getLogger(App.class);

    private static TodoService todoService;
    private static Scanner scanner;

    public static void main(String[] args) {
        todoService = new DefaultTodoService(new MapTodoRepository());
        scanner = new Scanner(System.in);

        log.info("Starting Todo Management System...");

        while (true) {
            displayMenu();
            String choice = scanner.nextLine();
            try {
                processMenuChoice(choice);
            } catch (Exception e) {
                log.error("An error occurred: {}", e.getMessage(), e);
                System.out.println("오류가 발생했습니다: " + e.getMessage());
            }
        }
    }

    private static void displayMenu() {
        System.out.println("\n=== Todo 관리 시스템 ===");
        System.out.println("1. Todo 등록");
        System.out.println("2. Todo 목록");
        System.out.println("3. Todo 상태 변경");
        System.out.println("4. Todo 삭제");
        System.out.println("5. Todo 검색");
        System.out.println("0. 종료");
        System.out.print("메뉴를 선택하세요: ");
    }

    private static void processMenuChoice(String choice) {
        switch (choice) {
            case "1" -> registerTodo();
            case "2" -> listTodos();
            case "3" -> updateTodoStatus();
            case "4" -> deleteTodo();
            case "5" -> searchTodo();
            case "0" -> {
                log.info("Exiting Todo Management System. Goodbye!");
                System.out.println("프로그램을 종료합니다.");
                System.exit(0);
            }
            default -> System.out.println("잘못된 선택입니다.");
        }
    }

    private static void registerTodo() {
        System.out.print("제목: ");
        String title = scanner.nextLine();

        System.out.print("설명: ");
        String description = scanner.nextLine();

        System.out.print("마감일(yyyy-MM-dd): ");
        String dueDateStr = scanner.nextLine();
        LocalDate dueDate = LocalDate.parse(dueDateStr);

        todoService.register(title, description, dueDate);
        System.out.println("Todo가 등록되었습니다.");
    }

    private static void listTodos() {
        List<Todo> todos = todoService.findAll();
        if (todos.isEmpty()) {
            System.out.println("등록된 Todo가 없습니다.");
            return;
        }

        for (Todo todo : todos) {
            System.out.printf("[%d] %s - %s (%s)%n",
                    todo.getId(),
                    todo.getTitle(),
                    todo.getTodoStatus().getStatus(),
                    todo.getDueDate().format(DateTimeFormatter.ISO_DATE));
        }
    }

    private static void updateTodoStatus() {
        System.out.print("Todo ID: ");
        Long id = Long.parseLong(scanner.nextLine());

        System.out.print("변경할 상태(완료/진행중): ");
        String status = scanner.nextLine();

        todoService.updateStatus(id, TodoStatus.fromString(status));
        System.out.println("상태가 변경되었습니다.");
    }

    private static void deleteTodo() {
        System.out.print("삭제할 Todo ID: ");
        Long id = Long.parseLong(scanner.nextLine());

        todoService.remove(id);
        System.out.println("Todo가 삭제되었습니다.");
    }

    private static void searchTodo() {
        System.out.println("1. 제목으로 검색");
        System.out.println("2. 날짜로 검색");
        System.out.print("검색 방법을 선택하세요: ");

        String searchChoice = scanner.nextLine();
        List<Todo> results;

        switch (searchChoice) {
            case "1" -> {
                System.out.print("검색할 제목: ");
                String keyword = scanner.nextLine();
                results = todoService.searchByTitle(keyword);
            }
            case "2" -> {
                System.out.print("검색할 날짜(yyyy-MM-dd): ");
                String dateStr = scanner.nextLine();
                LocalDate date = LocalDate.parse(dateStr);
                results = todoService.searchByDate(date);
            }
            default -> {
                System.out.println("잘못된 선택입니다.");
                return;
            }
        }

        if (results.isEmpty()) {
            System.out.println("검색 결과가 없습니다.");
            return;
        }

        for (Todo todo : results) {
            System.out.printf("[%d] %s - %s (%s)%n",
                    todo.getId(),
                    todo.getTitle(),
                    todo.getTodoStatus().getStatus(),
                    todo.getDueDate().format(DateTimeFormatter.ISO_DATE));
        }
    }
}
