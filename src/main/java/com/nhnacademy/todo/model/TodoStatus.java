package com.nhnacademy.todo.model;

public enum TodoStatus {
    COMPLETED("완료"), IN_PROGRESS("진행중"), READY("대기");

    private String status;

    public String getStatus() {
        return status;
    }

    TodoStatus(String status) {
        this.status = status;
    }

    // 문자열(예: "READY")을 넣으면 Enum을 찾아주는 기능
    public static TodoStatus fromString(String text) {
        try {
            return TodoStatus.valueOf(text.toUpperCase());
        } catch (IllegalArgumentException e) {
            for (TodoStatus b : TodoStatus.values()) {
                if (b.status.equals(text)) {
                    return b;
                }
            }
            throw new IllegalArgumentException("일치하는 상태값이 없습니다: " + text);
        }
    }
}
