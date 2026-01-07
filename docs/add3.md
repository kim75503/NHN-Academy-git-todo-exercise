# 추가 구현 3 - Lombok을 이용한 코드 간소화

이 문서는 반복되는 코드(Getter, Setter, 생성자 등)를 직접 작성하지 않고도 자동으로 만들어주는 **Lombok(롬복)** 라이브러리를 적용하는 과정을 안내합니다. 이를 통해 핵심 로직에 더 집중할 수 있는 깔끔한 코드를 만드는 법을 배웁니다.

---

## 1. Lombok 라이브러리 소개
자바 개발을 하다 보면 필드마다 Getter, Setter를 만들고 여러 종류의 생성자를 만드는 등, 단순하고 반복적인 코드를 많이 작성하게 됩니다. 이를 '보일러플레이트(Boilerplate) 코드'라고 합니다. Lombok은 어노테이션(@) 하나로 이런 코드들을 컴파일 시점에 자동으로 생성해줍니다.

### 구현 내용 (요구사항)
*   **의존성 설정**: `pom.xml` 파일에 Lombok 라이브러리를 추가합니다. (provided 스코프 사용)
*   **도메인 모델 리팩토링**: `Todo` 클래스에 작성된 모든 Getter, Setter, toString, 생성자 코드를 제거하고 Lombok 어노테이션으로 대체합니다.
*   **로깅 적용**: `App`, `DefaultTodoService`, `CsvTodoRepository` 등 로그가 필요한 클래스에서 기존 Logger 선언문을 제거하고 `@Slf4j`를 적용합니다.

### 주요 학습 포인트
1.  **어노테이션 기반 프로그래밍**:
    *   코드를 직접 작성하지 않아도 어노테이션을 통해 특정 기능을 부여하는 자바의 효율적인 개발 방식을 익힙니다.
2.  **생산성 향상**:
    *   반복적인 코드가 줄어들었을 때 코드를 읽기가 얼마나 편해지는지, 그리고 유지보수가 얼마나 쉬워지는지 체감합니다.
3.  **라이브러리와 IDE 도구의 관계**:
    *   Lombok처럼 컴파일 시점에 개입하는 라이브러리를 사용할 때, 개발 도구(IDE)에서 추가 설정이 왜 필요한지 이해합니다.

### 상세 가이드 (힌트)
*   **`@Getter`**: 클래스의 모든 필드에 대해 데이터를 읽어오는 메서드(`getId()`, `getTitle()` 등)를 자동으로 생성합니다.
*   **`@Setter`**: 클래스의 모든 필드에 대해 데이터를 저장하거나 수정하는 메서드(`setId()`, `setTitle()` 등)를 자동으로 생성합니다.
*   **`@ToString`**: 객체가 가진 필드 값들을 한눈에 확인할 수 있도록 문자열로 예쁘게 출력해주는 `toString()` 메서드를 생성합니다.
*   **`@NoArgsConstructor`**: 파라미터(매개변수)가 하나도 없는 '기본 생성자'를 생성합니다. (Jackson 등 라이브러리 연동 시 필수)
*   **`@AllArgsConstructor`**: 클래스의 모든 필드를 파라미터로 받아서 초기화해주는 생성자를 생성합니다.
*   **`@Slf4j`**: `log.info()`, `log.error()`를 바로 쓸 수 있게 `log` 변수를 자동으로 만들어줍니다.

---

## 2. Lombok 사용 예시

### A. 도메인 모델 리팩토링 (Todo 클래스)

Lombok을 사용하면 수십 줄의 코드를 단 몇 줄의 어노테이션으로 줄일 수 있습니다.

**기존 코드 (Lombok 적용 전):**
```java
public class Todo {
    private Long id;
    private String title;

    public Todo() {}

    public Todo(Long id, String title) {
        this.id = id;
        this.title = title;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    @Override
    public String toString() {
        return "Todo(id=" + id + ", title=" + title + ")";
    }
}
```

**Lombok 적용 후:**
```java
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Todo {
    private Long id;
    private String title;
}
```

### B. 로깅 환경 개선 (@Slf4j)

클래스마다 반복적으로 작성하던 로거 선언 코드를 생략할 수 있습니다.

**기존 코드 (Lombok 적용 전):**
```java
public class TodoService {
    private static final Logger log = LoggerFactory.getLogger(TodoService.class);

    public void register(String title) {
        log.info("등록 시도: {}", title);
    }
}
```

**Lombok 적용 후:**
```java
@Slf4j
public class TodoService {
    public void register(String title) {
        log.info("등록 시도: {}", title);
    }
}
```

---

## 3. 실습 단계

1.  **환경 준비**: VS Code나 IntelliJ에서 'Lombok' 플러그인이 설치되어 있고 활성화되어 있는지 확인하세요.
2.  **의존성 추가**: `pom.xml`의 `<dependencies>` 섹션에 아래 코드를 추가합니다.
    ```xml
    <dependency>
        <groupId>org.projectlombok</groupId>
        <artifactId>lombok</artifactId>
        <version>1.18.30</version>
        <scope>provided</scope>
    </dependency>
    ```
    *(참고: provided 스코프는 컴파일 시에만 필요하고 실행 시에는 이미 코드가 생성되어 라이브러리가 필요 없음을 의미합니다.)*
3.  **모델 클래스 수정**: `Todo.java` 파일로 가서 직접 작성한 Getter/Setter/생성자/toString을 모두 삭제하고 클래스 위에 Lombok 어노테이션들을 붙입니다.
4.  **로깅 코드 수정**: `App.java`, `DefaultTodoService.java` 등에서 `LoggerFactory.getLogger()`로 선언된 부분을 지우고 클래스 위에 `@Slf4j`를 붙입니다. 기존 `log.info()` 등의 코드는 그대로 동작합니다.
5.  **검증**: 프로젝트를 빌드(`mvn clean compile`)하고 테스트 코드가 여전히 정상적으로 통과하는지 확인합니다.

---

### 학습 팁
*   Lombok을 사용하면 코드는 짧아지지만, 실제로는 보이지 않는 코드가 많이 생성됩니다. IDE의 'Outline' 뷰 등을 통해 실제로 어떤 메서드들이 생겨났는지 확인해 보세요.
*   모든 곳에 `@Setter`를 붙이는 것이 항상 좋을까요? 객체의 데이터를 함부로 바꾸지 못하게 해야 하는 상황(불변성)에서는 어떻게 해야 할지 고민해 보세요.
