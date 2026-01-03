package com.nhnacademy;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App
{

    static class TodoItem{

        long id;
        String subject;
        LocalDate date;

        public TodoItem(long id, String subject, LocalDate date) {
            this.id = id;
            this.subject = subject;
            this.date = date;
        }

        public long getId() {
            return id;
        }

        public String getSubject() {
            return subject;
        }

        public LocalDate getDate() {
            return date;
        }
    }

    static ArrayList<TodoItem> todoList = new ArrayList<>();

    public static void main( String[] args ) {

        String menu = """   
           ====================================
           TODO LIST APP
           ====================================
           
           1. TODO 추가
           2. TODO 조회
           3. TODO 전체목록 조회
           0. 종료
           
           메뉴 번호를 입력하세요
           """;

        System.out.println(menu);

        while (true) {

            Scanner scanner = new Scanner(System.in);
            int menuNum = scanner.nextInt();
            System.out.println("selected menu : " + menuNum);

            if (menuNum == 0) {
                break;
            }

            switch (menuNum) {
                case 1:
                    scanner.nextLine(); // 버퍼 비우기

                    System.out.println("아이디 입력하세요 ( ex) 1,2,3 .... ");
                    long id = scanner.nextLong();

                    scanner.nextLine(); // 버퍼 비우기

                    System.out.println("제목을 입력하세요 ( ex) java 공부 )");
                    String subject = scanner.nextLine();

                    System.out.println("날짜를 입력하세요 ( format : yyyy-mm-dd) ");
                    String date = scanner.nextLine();

                    TodoItem todoItem = new TodoItem(id,subject,LocalDate.parse(date));
                    todoList.add(todoItem);

                    System.out.println("등록완료!");
                    break;
                case 2:
                    scanner.nextLine();
                    System.out.println("조회할 TODO ID를 입력하세요");
                    long targetId = scanner.nextLong();
                    TodoItem selectedTodoItem = todoList.stream().filter(o->o.getId() == targetId).findFirst().orElse(null);

                    System.out.println("=====================================");
                    System.out.println( "아이디:%d".formatted(selectedTodoItem.getId()));
                    System.out.println( "제목:%s".formatted(selectedTodoItem.getSubject()));
                    System.out.println("날짜:%s".formatted(selectedTodoItem.getDate().toString()));
                    System.out.println("=====================================");
                    break;

                case 3:
                    scanner.nextLine();
                    System.out.println("=====================================");
                    System.out.println("전체 TODO LIST 출력");
                    System.out.println("=====================================");

                    for(int i=0;i<todoList.size();i++){
                        System.out.println("=====================================");
                        System.out.println( "아이디:%d".formatted(todoList.get(i).getId()));
                        System.out.println( "제목:%s".formatted(todoList.get(i).getSubject()));
                        System.out.println("날짜:%s".formatted(todoList.get(i).getDate().toString()));
                        System.out.println("=====================================");
                    }
                    break;

                case 0:
                    System.out.println("프로그램을 종료합니다.");
                    break;
            }

        }
    }

}
