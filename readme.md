# 자바 기반 Todo 관리 시스템 구현

## 1. 프로젝트 개요

본 프로젝트는 할 일(Todo)을 등록, 수정, 삭제, 검색하는 콘솔 기반 시스템을 만드는 것입니다. 제공된 **인터페이스(규격)**와 **테스트 코드**를 바탕으로 실제 동작하는 로직을 완성하는 것이 목표입니다.

* **개발 환경**: Java 21, Maven, VS Code
* **사용 도구**: JUnit 5, Mockito (테스트용)

---

## 2. 도메인 모델 명세 (구현해야 할 클래스)

### 2.1 TodoStatus (상태 관리 Enum)

할 일의 상태를 정의합니다.

* **상태**: `진행중(IN_PROGRESS)`, `완료(COMPLETED)`
* **필수 메서드**: `fromString(String text)`
* "완료"를 입력하면 `COMPLETED`를, "진행중"을 입력하면 `IN_PROGRESS`를 반환해야 합니다.
* 일치하는 문자열이 없으면 `IllegalArgumentException`을 던집니다.

### 2.2 Todo (데이터 객체)

할 일의 정보를 담는 클래스입니다.

* **필드**: `id`(번호), `title`(제목), `todoStatus`(상태), `dueDate`(마감일), `description`(설명)
* **생성자**: 객체가 만들어질 때 반드시 제목과 날짜가 올바른지 검사해야 합니다.
* **기본 상태**: 처음 등록되는 Todo는 항상 `진행중(IN_PROGRESS)` 상태여야 합니다.

#### 필드 제약사항

1. **필수 필드**
    - `id`: 고유 식별자로 null이 아니며 0보다 큰 양수여야 합니다.
    - `title`: null이 아니며 비어있지 않은 문자열이어야 합니다.
    - `todoStatus`: null이 아니며, 생성 시 자동으로 IN_PROGRESS로 설정됩니다.
    - `dueDate`: null이 아니며 현재 날짜와 같거나 이후여야 합니다.

2. **선택 필드**
    - `description`: null 허용되는 선택적 필드입니다.

3. **생성 시 검증**
    - 필수 필드가 누락되면 `IllegalArgumentException`이 발생합니다.
    - 제목이 빈 문자열이면 `IllegalArgumentException`이 발생합니다.
    - 마감일이 과거 날짜면 `IllegalArgumentException`이 발생합니다.

---

## 3. 핵심 인터페이스 (구현해야 할 규격)

학생들은 아래 두 인터페이스를 상속받아 실제 로직(`MemoryTodoRepository`, `DefaultTodoService`)을 작성해야 합니다.

### 3.1 TodoRepository (저장소)

데이터를 저장하고 찾아오는 역할을 합니다.

```java
public interface TodoRepository {
    Optional<Todo> save(Todo todo);                     // 저장
    List<Todo> findAll();                               // 전체 목록 조회
    Optional<Todo> findById(Long id);                   // ID로 찾기
    boolean update(Long id, Todo updateTodo);           // 수정
    boolean deleteById(Long id);                        // 삭제
    List<Todo> findAllByTitleContains(String keyword);  // 제목 키워드 검색
    List<Todo> findAllByDueDate(LocalDate date);        // 특정 날짜 검색
    List<Todo> findAllByDueDateBetween(LocalDate start, LocalDate end); // 기간 검색
}

```

### 3.2 TodoService (비즈니스 로직)

사용자의 요청을 처리하고 규칙을 체크합니다.

```java
public interface TodoService {
    void register(String title, LocalDate dueDate);      // 등록
    void updateTodo(Long id, String title, String desc, LocalDate date); // 수정
    void updateStatus(Long id, TodoStatus todoStatus);   // 상태 변경
    void remove(Long id);                                // 삭제
    List<Todo> searchByTitle(String keyword);            // 제목 검색
    List<Todo> searchByDate(LocalDate date);             // 날짜 검색
}

```

---

## 4. 유효성 검사 및 예외 처리 (필수 규칙)

프로그램이 멈추지 않고 정확하게 동작하도록 아래 규칙을 코드로 구현하세요.

### 4.1 입력값 검사 (TodoValidator)

* **제목**: 비어있거나(`""`), 공백(`" "`)이거나, `null`이면 안 됩니다.
* **마감일**: `null`이거나, 오늘보다 이전(과거) 날짜면 안 됩니다.
* **ID**: 반드시 0보다 큰 양수여야 합니다.

### 4.2 상황별 에러 처리 (Exception)

* **ID 없음**: 수정/삭제하려는데 해당 ID가 없으면 `TodoNotFoundException` 발생.
* **상태 중복**: 이미 '완료'인 항목을 다시 '완료'로 바꾸려 하면 `AlreadyInStatusException` 발생.
* **날짜 오류**: 검색 시 시작 날짜가 종료 날짜보다 뒤에 있으면 `InvalidSearchConditionException` 발생.
* **ID 중복**: 등록하려는 ID가 이미 존재하면 `DuplicateIdException` 발생.

---

## 5. 실습 성공 체크리스트 (Self-Check)
* 실습 진행 상황을 스스로 체크할 수 있는 목록입니다. 자세한 내용은 [checklist.md](.github/ISSUE_TEMPLATE/checklist.md) 를 참고하세요.

## 6. 추가 구현 과제 (Optional)

기본 기능을 모두 구현했다면, 아래 추가 과제에 도전해보세요.

* **[추가 구현 1] Maven 실행 가능한 JAR 생성**: [자세히 보기](docs/add1.md)
    * `maven-shade-plugin`을 사용하여 의존성이 포함된 단일 JAR 파일을 만드는 방법을 익힙니다.
* **[추가 구현 2] CSV 파일 저장소 구현**: [자세히 보기](docs/add2.md)
    * 메모리에만 저장되던 데이터를 CSV 파일로 저장하고 불러오는 기능을 구현하여 영속성을 확보합니다.

## 7. 학습 도움말

* **Stream API**: 저장소에서 제목이나 날짜로 검색할 때 `filter()`를 사용하면 코드가 아주 간결해집니다.
* **Optional**: 데이터가 있을 수도 있고 없을 수도 있는 경우(예: ID로 찾기)에 `null` 대신 사용하세요.
* **Log**: `System.out.println` 대신 `log.info()`를 사용해 실행 기록을 남기는 습관을 들여보세요.


## 7. Reference

* Java Stream API 문서: https://docs.oracle.com/javase/8/docs/api/java/util/stream/Stream.html
* Optional 가이드: https://docs.oracle.com/javase/8/docs/api/java/util/Optional.html
* JUnit 5 사용법: https://junit.org/junit5/docs/current/user-guide/
* Mockito 튜토리얼: https://site.mockito.org/
* Java 로깅 가이드: https://www.slf4j.org/manual.html


