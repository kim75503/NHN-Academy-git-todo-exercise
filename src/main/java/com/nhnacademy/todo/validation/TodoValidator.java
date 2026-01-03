package com.nhnacademy.todo.validation;

import java.time.LocalDate;

public class TodoValidator {
    /**
     * TODO#4-1: 필드 유효성 검사를 수행합니다.
     * ID: 반드시 0보다 큰 양수여야 합니다.
     * 제목: null이 아니며 비어있거나 공백이면 안 됩니다.
     * 마감일: null이 아니며 현재 날짜와 같거나 이후여야 합니다.
     */
    public static void validateFields(long id, String title, LocalDate dueDate) {
        // TODO#4-1: 유효성 검사 로직을 구현하세요.
        // 잘못된 값 입력 시 IllegalArgumentException을 던집니다.
    }

    /**
     * TODO#4-2: 수정 시 필드 유효성 검사를 수행합니다. (제목, 마감일)
     */
    public static void validateUpdateFields(String title, LocalDate dueDate) {
        // TODO#4-2: 수정 시 유효성 검사 로직을 구현하세요.
    }

    // TODO#4-3: TodoValidator 구현이 완료되었습니다. 다음 단계인 Exception 정의(TODO#5)로 넘어가세요.
}
