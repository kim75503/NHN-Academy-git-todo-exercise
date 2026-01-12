package com.nhnacademy.todo.repository.impl;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.nhnacademy.todo.exception.TodoParseException;
import com.nhnacademy.todo.exception.TodoStorageException;
import com.nhnacademy.todo.model.Todo;
import com.nhnacademy.todo.parser.Parser;

/**
 * CSV 파일 기반의 Todo 저장소 구현체입니다.
 * MapTodoRepository를 상속받아 메모리 저장소 기능을 활용하면서,
 * 파일 동기화 기능을 추가하여 데이터의 '영속성(Persistence)'을 보장합니다.
 */
public class CsvTodoRepository extends MapTodoRepository {
    // TODO#13-1: SLF4J Logger를 선언하세요.
    private static final Logger log = LoggerFactory.getLogger(CsvTodoRepository.class);

    private final String filePath;
    private final Parser<Todo> parser;

    public CsvTodoRepository(String filePath, Parser<Todo> parser) {
        // TODO#13-2: 초기 설정을 수행합니다. (부모 생성자 호출, filePath/parser 설정)
        // 파일이 없으면 생성(initFile)하고, 기존 데이터를 로드(load)합니다.
        super();
        this.filePath = filePath;
        this.parser = parser;

        initFile();
        load();
    }

    private void initFile() {
        // TODO#13-3: 파일이 존재하지 않으면 새 파일을 생성합니다.
        if(filePath == null || filePath.isBlank()){
            throw new IllegalArgumentException("filePath는 비어있을 수 없습니다.");
        }
        if(parser == null){
            throw new IllegalArgumentException("parser는 null일 수 없습니다.");
        }

        try{
            File file = new File(filePath);

            File parent = file.getParentFile();

            if(parent != null && !parent.exists()){
                parent.mkdirs();
            }
            if(!file.exists()){
                boolean created = file.createNewFile();
                log.debug("CSV 파일 생성: {} (created={})", filePath, created);
            }
        }catch(IOException e){
            throw new TodoParseException("CSV 파일 생성 실패 : " + filePath, e);
        }
    }

    private void load() {
        // TODO#13-4: Parser를 사용하여 CSV 파일로부터 데이터를 읽어 메모리 저장소(storage)에 저장합니다.
        try{
            List<Todo> todos = parser.parse(filePath);

            for(Todo t : todos){
                storage.put(t.getId(), t);
            }
        
        log.debug("CSV 로드 완료: {}건", storage.size());
            
        }catch(Exception e){
            throw new TodoParseException("CSV 로드 실패: " + filePath, e);
        }

    }

    private synchronized void syncToFile() throws TodoStorageException {
        // TODO#13-5: 메모리 저장소의 내용을 CSV 파일로 동기화합니다.
        // RandomAccessFile과 FileChannel을 사용하여 FileLock을 획득합니다.
        // 데이터를 CSV 형식(toCsvLine)으로 변환하여 기록합니다.
        
         // [심화] Checked Exception 활용하기
        // 파일 입출력 중 IOException이 발생하면, 앞서 정의한 TodoStorageException(TODO#5-6)으로 감싸서 던져보세요.
        // 이 때, 메서드 선언부에 throws TodoStorageException을 추가해야 할까요? 
        // 인터페이스(TodoRepository)에 정의되지 않은 Checked Exception을 던질 때의 제약사항을 고민해보세요.

        // TODO#13-5-1: 동기화 시작과 완료 시점에 로그를 남겨보세요.
        // 로깅을 통해 파일 입출력 작업이 언제 일어나는지 추적할 수 있습니다.
        // 예시: log.debug("Starting file synchronization to: {}", filePath);
        log.debug("Starting file synchronization to: {}", filePath);
        try(
        RandomAccessFile raf = new RandomAccessFile(filePath,"rw");
        FileChannel channel = raf.getChannel();
       FileLock lock = channel.lock())
        
        {raf.setLength(0);

        raf.write("id,title,status,dueDate,description\n".getBytes(StandardCharsets.UTF_8));


        List<Todo> todos = new ArrayList<>(storage.values());
        for(Todo t : todos){
            raf.write((toCsvLine(t) + "\n").getBytes(StandardCharsets.UTF_8));
        }
        log.debug("Finished file synchronization to: {} (count={})", filePath, todos.size());
        
    }catch (IOException e){
        log.error("File synchronization failed: {}", filePath, e);
        throw new TodoStorageException("파일 동기화 실패: " + filePath, e);
    }
       
    }

    private String toCsvLine(Todo todo) {
        // TODO#13-6: Todo 객체를 CSV 한 줄 형식으로 변환합니다.
        // 쉼표가 포함된 필드는 큰따옴표로 감쌉니다.

        String title = todo.getTitle();
        String description = todo.getDescription() == null ? "" : todo.getDescription();

    
        title = title.replace("\"", "\"\"");
        description = description.replace("\"", "\"\"");

    
        if (title.contains(",") || title.contains("\"") || title.contains("\n") || title.contains("\r")) {
            title = "\"" + title + "\"";
        }

        if (description.contains(",") || description.contains("\"") || description.contains("\n") || description.contains("\r")) {
         description = "\"" + description + "\"";
        }
        
         
       return String.format("%d,%s,%s,%s,%s",
       todo.getId(),title,todo.getTodoStatus().name(),todo.getDueDate(),description);
    }

    @Override
    public Optional<Todo> save(Todo todo) {
        // TODO#13-7: 부모의 save를 호출하여 메모리에 저장한 후, 파일에 동기화합니다.

        Optional<Todo> result = super.save(todo);

        if(result.isPresent()){
            try{
                syncToFile();
            }catch(TodoStorageException e){
                throw new TodoParseException("Todo 저장 후 파일 동기화 실패", e);
            }
        }
        return result;
    }

    @Override
    public boolean update(Long id, Todo updateTodo) {
        // TODO#13-8: 부모의 update를 호출한 후, 성공 시 파일에 동기화합니다.
        if(super.update(id, updateTodo)){
            try{
                syncToFile();
            }catch(TodoStorageException e){
                throw new TodoParseException("Todo update 후 파일 동기화 실패", e);
            }
            return true;
        }
            
        return false;
    }

    @Override
    public boolean deleteById(Long id) {
        // TODO#13-9: 부모의 deleteById를 호출한 후, 성공 시 파일에 동기화합니다.
        if(super.deleteById(id)){
            try{
                syncToFile();
            }catch(TodoStorageException e){
                throw new TodoParseException("Todo delet 후 파일 동기화 실패", e);
            }
            return true;
        }
        return false;
    }

    // TODO#14-1: CsvTodoRepository 구현이 완료되었습니다. CsvTodoRepositoryTest.java의 테스트 코드를 작성하고 검증하세요.
    // 검증이 완료되면 다음 단계인 IdGenerator(TODO#15)로 넘어가세요.
}
