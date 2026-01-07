# 추가 구현 5 - JSON 파일 저장소 활용

이 문서는 기존의 CSV 형식을 넘어, 실제 개발 현장에서 가장 많이 사용되는 **JSON(JavaScript Object Notation)** 형식으로 데이터를 영구적으로 저장하는 방법을 안내합니다. 외부 라이브러리를 가져와 사용하는 법을 배울 수 있습니다.

---

## 1. 데이터 저장 형식의 확장 (JSON)
단순한 텍스트 줄바꿈 방식인 CSV를 넘어, 더 체계적인 구조를 가진 JSON 형식으로 데이터를 저장하고 불러옵니다.

### 구현 내용 (요구사항)
*   **의존성 설정**: `pom.xml`에 Jackson 라이브러리를 추가합니다.
*   **JSON 저장소 구현**: `TodoRepository`를 상속받거나 구현하는 `JsonTodoRepository` 클래스를 생성합니다.
*   **직렬화 및 역직렬화**:
    *   **저장**: 전체 리스트를 JSON 파일(`todos.json`)에 기록합니다.
    *   **로드**: 프로그램 시작 시 JSON 파일을 읽어 리스트로 변환합니다.
*   **날짜 처리**: `LocalDate`와 같은 자바 8 날짜 타입을 처리할 수 있도록 Jackson 설정을 추가합니다.

### 주요 학습 포인트
1.  **외부 라이브러리 활용**:
    *   `pom.xml`을 통한 의존성 관리와 외부 도구(Jackson)를 프로젝트에 통합하는 법을 배웁니다.
2.  **데이터 포맷의 이해 (JSON)**:
    *   키-값(Key-Value) 구조의 JSON 형식이 어떻게 자바 객체와 매핑되는지 이해합니다.
3.  **직렬화(Serialization)와 역직렬화(Deserialization)**:
    *   객체 상태를 텍스트로 저장하고, 다시 객체로 복원하는 데이터 영속성(Persistence)의 원리를 익힙니다.

### 상세 가이드 (힌트)
*   **ObjectMapper 설정**: `LocalDate` 처리를 위해 `JavaTimeModule`을 등록해야 합니다.
    ```java
    ObjectMapper mapper = new ObjectMapper();
    mapper.registerModule(new JavaTimeModule());
    ```
*   **파일 읽기/쓰기**:
    *   `mapper.writeValue(new File("todos.json"), todoList)`
    *   `mapper.readValue(new File("todos.json"), new TypeReference<List<Todo>>(){})`

---

## 2. 실습 단계
1.  **의존성 추가**: `pom.xml`에 `jackson-databind`와 `jackson-datatype-jsr310` 라이브러리를 추가합니다.
    ```xml
    <dependency>
        <groupId>com.fasterxml.jackson.core</groupId>
        <artifactId>jackson-databind</artifactId>
        <version>2.15.2</version>
    </dependency>
    <dependency>
        <groupId>com.fasterxml.jackson.datatype</groupId>
        <artifactId>jackson-datatype-jsr310</artifactId>
        <version>2.15.2</version>
    </dependency>
    ```
2.  **클래스 생성**: `com.nhnacademy.todo.repository.impl` 패키지에 `JsonTodoRepository`를 만듭니다. (기존 `MapTodoRepository`를 상속받으면 구현이 훨씬 쉬워집니다.)
3.  **동기화 로직**: 데이터를 변경하는 메서드(`save`, `update`, `delete`) 호출 시마다 JSON 파일에 현재 메모리 데이터를 쓰는 `syncToFile()` 메서드를 구현합니다.
4.  **불러오기 로직**: 생성자에서 파일이 존재하면 JSON 데이터를 읽어 부모 클래스의 Map에 채워 넣습니다.
5.  **적용**: `App.main()`에서 `todoService`에 주입되는 저장소를 `JsonTodoRepository`로 교체합니다.
6.  **검증**: 데이터를 입력하고 프로그램을 종료한 뒤, 생성된 `todos.json` 파일을 열어 데이터가 잘 들어있는지 확인하고 프로그램을 다시 켰을 때 데이터가 유지되는지 확인합니다.

---

### 학습 팁
*   코드 한 줄 바꾸지 않고 메뉴에서 CSV와 JSON 저장소 중 하나를 선택해서 쓰게 하려면 어떤 구조가 필요할까요?
*   날짜 데이터(`LocalDate`)를 JSON으로 바꿀 때는 형식이 달라서 에러가 날 수 있습니다. 이럴 때는 `JavaTimeModule`이라는 추가 부품을 등록해야 합니다.
