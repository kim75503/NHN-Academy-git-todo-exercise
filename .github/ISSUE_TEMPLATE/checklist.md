---
name: 실습 제출 체크리스트
about: TODO구현 - 자가 점검을 위한 항목입니다.
title: " ${학번} - ${이름} 제출"
labels: ''
assignees: ''
---

# TODO구현 - 자가 점검표
구현을 완료한 항목은 대괄호 안에 `x`를 입력하여 `[x]`로 표시해 주세요.
---

## 1. 기본 구현 사항

### 기능 구현

* [ ] 새로운 Todo를 등록할 수 있고, 자동으로 IdGenerator를 통해 1번부터 번호가 부여되는가?
* [ ] searchByTitle(keyword) 메서드를 통해 제목에 특정 단어가 포함된 Todo 목록을 검색할 수 있는가? 
* [ ] updateStatus(id, todoStatus) 메서드를 통해 Todo의 상태를 완료(COMPLETED) 또는 진행중(IN_PROGRESS)으로 변경할 수 있는가?
* [ ] searchByDate(date)와 searchByRange(startDate, endDate) 메서드를 통해 특정 날짜 또는 기간 내의 Todo를 검색할 수 있는가?
* [ ] Todo 등록 시 제목(title) 외에 설명(description)을 추가할 수 있는가?
* [ ] 로깅 기능이 구현되어 있어 검색 결과나 경고 메시지가 로그에 기록되는가?

### 예외 처리 (테스트 통과 기준)

* [ ] 제목을 입력하지 않고 등록을 시도했을 때 IllegalArgumentException이 발생하는가?
* [ ] 과거 날짜로 마감일을 설정했을 때 InvalidSearchConditionException이 발생하는가?
* [ ] 존재하지 않는 번호(ID)를 삭제하려 할 때 TodoNotFoundException이 발생하는가?
* [ ] 이미 완료된 Todo의 상태를 다시 완료로 변경하려 할 때 AlreadyInStatusException이 발생하는가?
* [ ] 검색 키워드가 null이거나 공백일 때 IllegalArgumentException이 발생하는가?
* [ ] 검색 기간의 시작일이 종료일보다 늦을 때 InvalidSearchConditionException이 발생하는가?


### 테스트 및 품질

* [ ] **JUnit 테스트**: 작성한 모든 테스트 코드가 초록색(Pass)으로 표시되는가?
* [ ] **Mockito 활용**: 서비스 테스트 시 저장소(Repository)를 가짜 객체(Mock)로 만들어 테스트했는가?
* [ ] **캡슐화**: Todo 클래스의 필드들이 `private`으로 보호되어 있는가?
* [ ] **빌드 검증**: `mvn package` 실행 시 오류 없이 빌드되는가?


## 2. 추가 구현 사항

### [추가 1] 실행 가능한 JAR 생성 (Maven Shade Plugin)

* [ ] `pom.xml`에 `maven-shade-plugin` 설정이 포함되어 있는가?
* [ ] `MANIFEST.MF`에 메인 클래스(`com.nhnacademy.todo.App`)가 정확히 지정되어 있는가?
* [ ] `mvn package` 실행 후 `target/todo.jar`가 생성되는가?
* [ ] `java -jar target/todo.jar` 명령어를 통해 애플리케이션이 정상적으로 실행되는가?
* [ ] Maven 빌드 최적화를 위한 플러그인 설정이 적절히 되어 있는가?

### [추가 2] CSV 파일 기반 저장소 구현

* [ ] `TodoRepository` 인터페이스를 구현한 `CsvTodoRepository` 클래스가 존재하는가?
* [ ] `Parser<T>` 인터페이스와 `CsvTodoParser` 구현체가 존재하는가?
* [ ] 모든 Todo 데이터가 `todos.csv` 파일에 영구적으로 저장되고 관리되는가?
* [ ] 애플리케이션 시작 시 기존 CSV 파일에서 데이터를 로드하여 초기화하는가?
* [ ] 데이터의 변경(생성, 수정, 삭제)이 발생할 때마다 CSV 파일에 즉시 동기화되는가?
* [ ] CSV 파일의 필드 구조(`id`, `title`, `status`, `dueDate`, `description`)가 요구사항과 일치하는가?
* [ ] FileLock을 사용하여 동시성 제어가 구현되어 있는가?
* [ ] 파일 입출력 시 발생할 수 있는 예외(IOException 등)를 적절히 처리했는가?
* [ ] 큰따옴표로 감싸진 CSV 필드를 올바르게 파싱할 수 있는가?
* [ ] 문서화(JavaDoc) 및 코드 주석이 충분히 작성되어 있는가?

### [추가 3] Lombok을 이용한 코드 간소화

* [ ] `pom.xml`에 Lombok 의존성이 `provided` 스코프로 추가되어 있는가?
* [ ] `Todo` 클래스의 Getter, Setter, 생성자, toString이 Lombok 어노테이션으로 대체되었는가?
* [ ] `App`, `DefaultTodoService` 등 주요 클래스에 `@Slf4j`를 적용하여 로깅 코드를 간소화했는가?
* [ ] Lombok 적용 후에도 기존의 모든 테스트 코드가 정상적으로 통과하는가?

### [추가 4] 목록 정렬 기능 구현

* [ ] `TodoService`에 정렬된 목록을 반환하는 기능이 구현되어 있는가?
* [ ] `Comparator`를 활용하여 마감일순, ID순, 역순 정렬 로직이 작성되었는가?
* [ ] Stream API의 `sorted()` 메서드를 사용하여 원본 데이터를 훼손하지 않고 정렬하는가?
* [ ] 사용자 인터페이스(App)에서 정렬 기준을 선택하고 결과를 확인할 수 있는가?

### [추가 5] JSON 파일 저장소 구현

* [ ] Jackson 라이브러리(`jackson-databind`, `jackson-datatype-jsr310`) 의존성이 추가되어 있는가?
* [ ] `TodoRepository`를 상속받은 `JsonTodoRepository` 구현체가 존재하는가?
* [ ] `ObjectMapper` 설정에 `JavaTimeModule`을 등록하여 `LocalDate`를 정상적으로 처리하는가?
* [ ] 데이터 변경 시 `todos.json` 파일에 즉시 동기화(직렬화)되는가?
* [ ] 프로그램 재시작 시 JSON 파일로부터 데이터를 성공적으로 로드(역직렬화)하는가?

### [추가 6] 우선순위 필드 도입

* [ ] `HIGH`, `MEDIUM`, `LOW` 상수를 가진 `Priority` Enum이 정의되어 있는가?
* [ ] `Todo` 클래스에 `Priority` 필드가 추가되고 적절한 기본값(MEDIUM)이 설정되어 있는가?
* [ ] 새로운 할 일 등록 시 우선순위를 입력받고 저장소에 반영되는가?
* [ ] CSV 또는 JSON 저장소 파싱 로직에 우선순위 필드가 포함되어 있는가?

### [추가 7] 상속과 다형성 적용

* [ ] 공통 기능을 담은 추상 클래스(`AbstractTodo`) 또는 상속 구조가 설계되어 있는가?
* [ ] `BasicTodo`, `RecurringTodo` 등 성격에 따른 자식 클래스들이 구현되어 있는가?
* [ ] 자식 클래스에서 메서드 오버라이딩을 통해 고유한 동작(예: 반복 주기 갱신)이 구현되었는가?
* [ ] `TodoService`에서 부모 타입을 사용하여 다양한 종류의 객체를 다형성 있게 관리하는가?

### [추가 8] 전략 패턴 검증기 구현

* [ ] 유효성 검사를 위한 `TodoValidator` 인터페이스가 정의되어 있는가?
* [ ] `LengthValidator`, `BadWordValidator`, `DateValidator` 등 독립적인 검증기들이 구현되었는가?
* [ ] `DefaultTodoService`에서 검증기 리스트를 순회하며 유효성 검사를 수행하는가?
* [ ] 새로운 검증 규칙 추가 시 기존 서비스 코드를 수정하지 않아도 되는 유연한 구조인가?

### [추가 9] 할 일 추천 및 대기열 (Queue 활용)

* [ ] `PriorityQueue`를 사용하여 할 일 추천 엔진이 구현되어 있는가?
* [ ] 마감일과 우선순위를 복합적으로 고려한 정렬 규칙(`Comparator`)이 설정되었는가?
* [ ] 추천 메뉴 호출 시 대기열에서 가장 적절한 항목을 꺼내서(poll) 보여주는가?
* [ ] Queue 자료구조의 특성(FIFO 및 우선순위 처리)이 로직에 올바르게 반영되었는가?

### [추가 10] 상태별 그룹화 및 통계 (Map 활용)

* [ ] `TodoStatus`를 키로 사용하여 할 일을 그룹화하는 `Map` 로직이 구현되었는가?
* [ ] `computeIfAbsent()` 등 효율적인 Map API를 사용하여 데이터를 분류하는가?
* [ ] 전체 할 일 대비 완료된 할 일의 비율(%)이 정확하게 계산되어 출력되는가?
* [ ] 사용자 정의 객체나 Enum을 Key로 사용할 때의 주의사항(`equals`, `hashCode`)을 인지하고 있는가?

### [추가 11] 중복 없는 태그 시스템 (Set 활용)

* [ ] `HashSet`을 사용하여 할 일에 중복되지 않는 태그들을 저장할 수 있는가?
* [ ] 특정 할 일에 태그를 추가하거나 삭제하는 기능이 구현되어 있는가?
* [ ] Stream API의 `anyMatch()` 등을 활용하여 특정 태그가 포함된 할 일을 검색할 수 있는가?
* [ ] 목록 출력 시 해당 할 일이 가진 모든 태그가 지정된 형식으로 함께 표시되는가?


