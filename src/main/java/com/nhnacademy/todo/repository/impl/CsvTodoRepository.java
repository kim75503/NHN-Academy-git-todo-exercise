package com.nhnacademy.todo.repository.impl;

import com.nhnacademy.todo.model.Todo;
import com.nhnacademy.todo.model.TodoStatus;
import com.nhnacademy.todo.parser.Parser;
import com.nhnacademy.todo.repository.TodoRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class CsvTodoRepository implements TodoRepository {
    private static final Logger log = LoggerFactory.getLogger(CsvTodoRepository.class);
    private final String filePath;
    private final Parser<Todo> parser;
    private final Map<Long, Todo> storage = new ConcurrentHashMap<>();

    public CsvTodoRepository(String filePath, Parser<Todo> parser) {
        this.filePath = filePath;
        this.parser = parser;
        initFile();
        load();
    }

    private void initFile() {
        File file = new File(filePath);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                log.error("CSV 파일을 생성할 수 없습니다: {}", filePath, e);
                throw new UncheckedIOException(e);
            }
        }
    }

    private void load() {
        try {
            List<Todo> todos = parser.parse(filePath);
            for (Todo todo : todos) {
                storage.put(todo.getId(), todo);
            }
        } catch (Exception e) {
            log.error("CSV 데이터를 로드하는 중 오류가 발생했습니다.", e);
        }
    }

    private synchronized void syncToFile() {
        try (RandomAccessFile raf = new RandomAccessFile(filePath, "rw");
             FileChannel channel = raf.getChannel()) {
            
            try (FileLock lock = channel.lock()) {
                raf.setLength(0); // 파일 내용 초기화
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(raf.getFD()))) {
                    for (Todo todo : storage.values()) {
                        writer.write(toCsvLine(todo));
                        writer.newLine();
                    }
                }
            }
        } catch (IOException e) {
            log.error("CSV 파일 동기화 중 오류 발생: {}", filePath, e);
            throw new UncheckedIOException(e);
        }
    }

    private String toCsvLine(Todo todo) {
        String title = todo.getTitle();
        if (title.contains(",")) {
            title = "\"" + title + "\"";
        }
        String description = todo.getDescription();
        if (description != null && description.contains(",")) {
            description = "\"" + description + "\"";
        }
        return String.format("%d,%s,%s,%s,%s",
                todo.getId(),
                title,
                todo.getTodoStatus().name(),
                todo.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE),
                description != null ? description : "");
    }

    @Override
    public Optional<Todo> save(Todo todo) {
        storage.put(todo.getId(), todo);
        syncToFile();
        return Optional.of(todo);
    }

    @Override
    public List<Todo> findAll() {
        return new ArrayList<>(storage.values());
    }

    @Override
    public Optional<Todo> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public boolean update(Long id, Todo updateTodo) {
        if (storage.containsKey(id)) {
            storage.replace(id, updateTodo);
            syncToFile();
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteById(Long id) {
        if (storage.remove(id) != null) {
            syncToFile();
            return true;
        }
        return false;
    }

    @Override
    public List<Todo> findAllByTitleContains(String keyword) {
        return storage.values().stream()
                .filter(todo -> todo.getTitle() != null && todo.getTitle().contains(keyword))
                .collect(Collectors.toList());
    }

    @Override
    public List<Todo> findAllByDueDate(LocalDate date) {
        return storage.values().stream()
                .filter(todo -> todo.getDueDate() != null && todo.getDueDate().equals(date))
                .collect(Collectors.toList());
    }

    @Override
    public List<Todo> findAllByDueDateBetween(LocalDate startDate, LocalDate endDate) {
        return storage.values().stream()
                .filter(todo -> {
                    LocalDate dueDate = todo.getDueDate();
                    return dueDate != null && !dueDate.isBefore(startDate) && !dueDate.isAfter(endDate);
                })
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsById(Long id) {
        return storage.containsKey(id);
    }
}
