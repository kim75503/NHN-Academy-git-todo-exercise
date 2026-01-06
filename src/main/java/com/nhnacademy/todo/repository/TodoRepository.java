package com.nhnacademy.todo.repository;

import com.nhnacademy.todo.model.Todo;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

/**
 * Todo 저장소 인터페이스입니다.
 * 인터페이스를 사용함으로써 '다형성(Polymorphism)'을 구현하고,
 * 서비스 계층과 데이터 저장소 계층 간의 '약한 결합(Loose Coupling)'을 유지할 수 있습니다.
 * 이를 통해 나중에 저장소의 구현 방식(Map, List, CSV, DB 등)이 바뀌어도 서비스 코드를 수정할 필요가 없습니다.
 */
public interface TodoRepository {
    
    // TODO#6-1: 할 일을 저장합니다.
    /**
     * [Optional 활용] 저장 결과를 Optional로 감싸서 반환합니다.
     * - 왜 return 타입으로 사용하는가?
     *   호출자에게 "값이 없을 수도 있음"을 명시적으로 알리고, null을 직접 다루는 위험을 줄이기 위함입니다.
     *   저장이 실패할 가능성(예: 중복 ID 등)이 있거나, 저장된 객체를 안전하게 전달하기 위해 사용합니다.
     * 
     * [참고 링크]
     * - Java Optional 공식 가이드: https://dev.java/learn/optional/
     * - Java Optional 가이드 (Baeldung): https://www.baeldung.com/java-optional
     */
    Optional<Todo> save(Todo todo);

    // TODO#6-2: 모든 할 일 목록을 반환합니다.
    List<Todo> findAll();

    // TODO#6-3: ID에 해당하는 할 일을 찾아 반환합니다.
    /**
     * [Optional 활용] 검색 결과가 없을 수도 있는 경우 Optional을 사용합니다.
     * - 언제 사용하는가?
     *   조회 결과가 '0개'가 아닌 '없음(null)'일 수 있는 경우에 가장 적합한 반환 타입입니다.
     *   이를 통해 호출자에게 결과가 비어있을 수 있음을 명시적으로 알리고, null 체크를 강제하지 않아도 됩니다.
     */
    Optional<Todo> findById(Long id);

    // TODO#6-4: ID에 해당하는 할 일을 수정합니다.
    boolean update(Long id, Todo updateTodo);

    // TODO#6-5: ID에 해당하는 할 일을 삭제합니다.
    boolean deleteById(Long id);
    
    // TODO#6-6: 제목에 키워드가 포함된 할 일 목록을 검색합니다.
    List<Todo> findAllByTitleContains(String keyword);

    // TODO#6-7: 특정 마감일에 해당하는 할 일 목록을 검색합니다.
    List<Todo> findAllByDueDate(LocalDate date);

    // TODO#6-8: 시작일과 종료일 사이의 마감일을 가진 할 일 목록을 검색합니다.
    List<Todo> findAllByDueDateBetween(LocalDate startDate, LocalDate endDate);

    // TODO#6-9: ID가 존재하는지 확인합니다.
    boolean existsById(Long id);

    // TODO#6-10: TodoRepository 인터페이스 정의가 완료되었습니다. 다음 단계인 MapTodoRepository(TODO#7)로 넘어가세요.
}
