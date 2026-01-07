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

학생들은 아래 두 인터페이스를 상속받아 실제 로직(`MapTodoRepository`, `ListTodoRepository`, `DefaultTodoService`)을 작성해야 합니다.

### 3.1 TodoRepository (저장소)

데이터를 저장하고 찾아오는 역할을 합니다. 학습자는 `MapTodoRepository`(Map 기반)와 `ListTodoRepository`(List 기반)를 각각 구현하며 자료구조의 차이를 익힙니다.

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
    boolean existsById(Long id);                        // ID 존재 여부 확인
}

```

### 3.2 TodoService (비즈니스 로직)

사용자의 요청을 처리하고 규칙을 체크합니다.

```java
public interface TodoService {
    void register(String title, LocalDate dueDate);      // 등록
    void register(String title, String description, LocalDate dueDate); // 설명 포함 등록
    void updateTodo(Long id, String title, String desc, LocalDate date); // 수정
    void updateStatus(Long id, TodoStatus todoStatus);   // 상태 변경
    void remove(Long id);                                // 삭제
    List<Todo> searchByTitle(String keyword);            // 제목 검색
    List<Todo> searchByDate(LocalDate date);             // 날짜 검색
    List<Todo> searchByRange(LocalDate start, LocalDate end); // 기간 검색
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
* **파일 오류 (Checked)**: 파일 저장소 작업 중 예기치 못한 입출력 오류 발생 시 `TodoStorageException` 발생. (Checked Exception 활용 연습)

---

## 5. 실습 성공 체크리스트 (Self-Check)
* 실습 진행 상황을 스스로 체크할 수 있는 목록입니다. 자세한 내용은 [checklist.md](.github/ISSUE_TEMPLATE/checklist.md) 를 참고하세요.

## 6. 추가 구현 과제 (Optional)

기본 기능을 모두 구현했다면, 아래 추가 과제에 도전해보세요.

* **[추가 구현 1] 실행 가능한 JAR 파일 만들기**: [자세히 보기](docs/add1.md)
    * `maven-shade-plugin`을 사용하여 어디서든 실행할 수 있는 단일 파일을 만드는 방법을 익힙니다.
* **[추가 구현 2] 파일에 데이터 저장하기 (CSV 활용)**: [자세히 보기](docs/add2.md)
    * 메모리에만 저장되던 데이터를 텍스트 파일(CSV)로 저장하고 불러오는 법을 배웁니다.
* **[추가 구현 3] Lombok을 이용한 코드 간소화**: [자세히 보기](docs/add3.md)
    * Lombok을 사용하여 반복되는 코드를 줄이고 가독성을 높이는 법을 익힙니다.
* **[추가 구현 4] 목록 정렬 기능 추가**: [자세히 보기](docs/add4.md)
    * 마감일이나 번호 순서대로 목록을 보여주는 정렬 기능을 구현합니다.
* **[추가 구현 5] JSON 파일 저장소 활용**: [자세히 보기](docs/add5.md)
    * 더 체계적인 형식인 JSON을 사용하여 데이터를 저장하는 법을 익힙니다.
* **[추가 구현 6] 할 일에 우선순위 부여하기**: [자세히 보기](docs/add6.md)
    * 할 일마다 중요도를 표시하고 관리하는 기능을 추가합니다.
* **[추가 구현 7] 할 일의 종류 다양화 (상속과 다형성)**: [자세히 보기](docs/add7.md)
    * 성격이 다른 여러 종류의 할 일을 체계적으로 관리하는 법을 배웁니다.
* **[추가 구현 8] 검증 로직의 유연한 확장**: [자세히 보기](docs/add8.md)
    * 상황에 따라 검사 규칙을 자유롭게 갈아 끼울 수 있는 유연한 구조를 설계합니다.
* **[추가 구현 9] 할 일 추천 및 대기열 (Queue 활용)**: [자세히 보기](docs/add9.md)
    * Queue 자료구조를 활용하여 가장 먼저 처리해야 할 일을 추천해주는 기능을 구현합니다.
* **[추가 구현 10] 상태별 그룹화 및 통계 (Map 활용)**: [자세히 보기](docs/add10.md)
    * Map 자료구조를 활용하여 할 일을 상태별로 분류하고 통계를 내는 기능을 구현합니다.
* **[추가 구현 11] 중복 없는 태그 시스템 (Set 활용)**: [자세히 보기](docs/add11.md)
    * Set 자료구조를 활용하여 중복되지 않는 태그 기능을 추가합니다.

## 7. 학습 도움말

* **Stream API**: 저장소에서 제목이나 날짜로 검색할 때 `filter()`를 사용하면 코드가 아주 간결해집니다.
* **Optional**: 데이터가 있을 수도 있고 없을 수도 있는 경우(예: ID로 찾기)에 `null` 직접 반환 대신 사용합니다. 
    - **왜 사용하는가?**: 호출자에게 "데이터가 없을 수도 있음"을 명시적으로 알리고, `NullPointerException`을 방지하며, 선언적인 예외 처리(`orElseThrow`)나 기본값 설정(`orElse`)을 가능하게 합니다.
    - **언제 사용하는가?**: 
        - **메서드 반환 타입**: 결과가 없을 수 있는 조회 메서드의 반환 타입으로 가장 권장됩니다.
        - **주의**: 메서드 인자(Parameter)나 클래스의 필드(Field)로 사용하는 것은 권장되지 않습니다. (직렬화 문제 및 설계 의도에 어긋남)
    - **주요 메서드**:
        - `isPresent()`, `isEmpty()`: 값의 존재 여부 확인
        - `ifPresent(Consumer)`: 값이 있을 때만 특정 로직 실행
        - `orElse(T)`: 값이 없을 때 기본값 반환
        - `orElseThrow()`: 값이 없을 때 예외 발생 (비즈니스 예외 처리에 유용)
        - `map()`, `filter()`: Optional 내부 값을 변환하거나 조건에 따라 필터링
* **Generic (제네릭)**: 클래스나 인터페이스에서 사용할 타입을 미리 정하지 않고, 실제 사용할 때 파라미터로 지정하는 기법입니다.
    - **타입 파라미터 (<T>)**: 관례적으로 Type의 약자인 `T`를 많이 사용하며, 구현 시 실제 클래스명(예: `Todo`)으로 대체됩니다.
    - **이점**: 컴파일 시점에 타입을 체크해주어 안정성을 높이고, 형변환(Casting) 번거로움을 줄여줍니다.
    - **Parser<T>**: 이번 실습에서 CSV 파서 인터페이스를 제네릭으로 설계하여, 향후 Todo 외에 다른 객체도 파싱할 수 있는 구조를 학습합니다.
* **Log**: `System.out.println` 대신 `log.info()`, `log.error()` 등을 사용해 실행 기록을 남기는 습관을 들여보세요. 
    * `private static final Logger log = LoggerFactory.getLogger(YourClass.class);` 와 같이 선언하여 사용합니다.
    * 로그 레벨은 **TRACE < DEBUG < INFO < WARN < ERROR** 순으로 중요도가 높습니다. 설정된 레벨보다 중요도가 낮은 로그는 출력되지 않습니다.
    * 로그 레벨을 적절히 선택하여 사용하면 시스템 운영 및 디버깅에 큰 도움이 됩니다:
        * `ERROR`: 시스템 운영 중 예상치 못한 심각한 오류가 발생했을 때 사용합니다. (예: DB 연결 실패, 필수 파일 누락)
        * `WARN`: 당장 오류는 아니지만, 잠재적인 문제가 발생할 수 있는 상황이나 주의가 필요할 때 사용합니다. (예: 권장되지 않는 API 호출, 리소스 부족 경고)
        * `INFO`: 시스템의 주요 상태 변화나 비즈니스적으로 의미 있는 정보를 기록할 때 사용합니다. (예: 서비스 시작/종료, 사용자 등록 완료)
        * `DEBUG`: 개발 및 디버깅 단계에서 상세한 실행 과정을 추적하기 위해 사용합니다. (예: 쿼리 파라미터 확인, 특정 로직 진입 확인)
        * `TRACE`: 가장 상세한 정보를 기록하며, DEBUG보다 더 세밀한 추적이 필요할 때 사용합니다. (예: 메서드 시작/끝, 루프 내부 변수 값 확인)


## 8. 제출 방법

과제 제출 시 아래 형식으로 브랜치를 생성하여 제출해 주세요.

* **브랜치 명**: `feature/${학번}`

---

## 9. Reference

* Java Stream API 문서: https://docs.oracle.com/javase/8/docs/api/java/util/stream/Stream.html
* Optional 가이드: https://docs.oracle.com/javase/8/docs/api/java/util/Optional.html
* JUnit 5 사용법: https://junit.org/junit5/docs/current/user-guide/
* JUnit 5 Annotation 가이드 (Baeldung): https://www.baeldung.com/junit-5-annotations
* Mockito 튜토리얼: https://site.mockito.org/
* Mockito 입문 (Baeldung): https://www.baeldung.com/mockito-series
* Java 로깅 가이드: https://www.slf4j.org/manual.html
* SLF4J & Logback 사용법 (Baeldung): https://www.baeldung.com/slf4j-with-logback
* Optional 활용 가이드 (Baeldung): https://www.baeldung.com/java-optional
* Java Generics 가이드 (Baeldung): https://www.baeldung.com/java-generics
* Java Exceptions 가이드 (Baeldung): https://www.baeldung.com/java-exceptions


