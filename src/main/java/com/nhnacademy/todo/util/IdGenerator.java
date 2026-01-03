package com.nhnacademy.todo.util;

public class IdGenerator {
    private static long counter = 0;

    public static synchronized long increaseAndGet() {
        return ++counter;
    }
}
