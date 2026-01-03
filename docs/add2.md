# 추가 구현 2 - CSV 파일 기반의 TodoRepository 및 Parser 구현

## 0. 실습 가이드

본 실습은 기존 메모리 기반 저장소의 한계를 극복하기 위해 **파일 시스템을 이용한 데이터 영속화(Persistence)**를 구현하는 과정입니다. 아래 순서에 따라 구현을 진행하세요.

1. `Parser<T>` 인터페이스 정의 (`com.nhnacademy.todo.parser`)
2. `CsvTodoParser` 구현 및 테스트 (`com.nhnacademy.todo.parser.impl`)
3. `CsvTodoRepository` 구현 및 테스트 (`com.nhnacademy.todo.repository.impl`)

---

## 1. Parser 인터페이스 및 CsvTodoParser 구현 요구사항

CSV 파일의 데이터를 객체로 변환하는 범용적인 구조를 위해 `Parser` 인터페이스를 정의하고, 이를 구현한 `CsvTodoParser`를 작성합니다.

### A. Parser 인터페이스
- **패키지**: `com.nhnacademy.todo.parser`
- **구조**: 제네릭 인터페이스로 설계하여 다양한 타입의 파싱이 가능하도록 합니다.
- **메서드**: `List<T> parse(String filePath)` - 파일 경로를 받아 객체 리스트로 반환합니다.

### B. CsvTodoParser 구현
- **상속**: `Parser<Todo>` 인터페이스를 상속받아 구현합니다.
- **기능**:
  - `BufferedReader`를 사용하여 CSV 파일을 한 줄씩 읽습니다.
  - CSV 파싱 시 쉼표(`,`)를 기준으로 분리하되, 큰따옴표(`"`) 내의 쉼표는 구분자로 인식하지 않도록 정규표현식 등을 활용합니다.
  - 문자열 데이터를 `Todo` 객체의 각 필드 타입(`long`, `String`, `TodoStatus`, `LocalDate`)에 맞게 변환합니다.
  - 파싱 중 발생하는 예외를 적절히 처리하며, 유효하지 않은 라인은 무시합니다.

## 2. CsvTodoRepository 구현 요구사항

### 1. 기본 동작
- `MapTodoRepository`를 상속(`extends`)받아 구현하는 것을 권장합니다. (상속을 사용하지 않을 경우 `TodoRepository` 인터페이스를 직접 구현해야 합니다.)
- 모든 Todo 데이터는 `todos.csv` 파일에 저장하여 영구적으로 관리합니다.
- **의존성 주입**: 생성자를 통해 `filePath`와 `Parser<Todo>`를 주입받아 사용합니다.
- **내부 저장소**: 부모 클래스인 `MapTodoRepository`의 저장소(storage)를 활용합니다.
- 애플리케이션 시작 시, 주입된 `Parser`를 사용하여 기존 CSV 파일에서 데이터를 로드하고 메모리 저장소를 초기화합니다.
- 데이터의 변경 사항(생성, 수정, 삭제)은 즉시 CSV 파일에 동기화(`syncToFile`)되어야 합니다.

### 2. CSV 파일 구조
- **파일명**: `todos.csv`
- **필드 구분자**: 쉼표(`,`)
- **저장 필드**: `id`, `title`, `status`, `dueDate`, `description` 순서로 저장
- **날짜 형식**: `yyyy-MM-dd` (예: 2026-01-03)

**데이터 예시:**
```csv
1,과제 제출하기,READY,2026-01-05,AIOT 프로젝트 결과물 제출
2,마트 장보기,IN_PROGRESS,2026-01-03,"우유, 계란, 사과 구매"
3,운동하기,COMPLETED,2026-01-02,공원에서 30분 달리기
4,부모님 안부 전화,READY,2026-01-04,주말 저녁에 전화드리기
5,자바 복습하기,IN_PROGRESS,2026-01-10,컬렉션 프레임워크와 스트림 API 학습
```

### 3. 주요 기능 구현 안내

#### A. 인터페이스 및 상속 구조 활용 힌트
- **Parser 인터페이스**: 제네릭을 사용하여 확장성을 고려합니다.
  ```java
  public interface Parser<T> {
      List<T> parse(String filePath);
  }
  ```
- **Repository 상속 구조**: `CsvTodoRepository`를 처음부터 끝까지 구현하기보다는, 이미 메모리 기반으로 동작하는 `MapTodoRepository`를 상속(`extends`)받아 기능을 확장하는 것을 권장합니다.
  - `MapTodoRepository`는 이미 `ConcurrentHashMap` 저장소와 기본적인 CRUD 기능을 가지고 있습니다.
  - `CsvTodoRepository`에서는 데이터의 변경이 일어나는 메서드(`save`, `update`, `deleteById`)를 오버라이딩(`@Override`)하여, 부모의 기능을 호출한 뒤 파일에 동기화(`syncToFile`)하는 로직만 추가하면 코드를 훨씬 간결하게 유지할 수 있습니다.
  - **힌트**: `super.save(todo)`와 같이 부모 클래스의 메서드를 활용하세요.

#### B. CSV 파일 입출력 및 동기화
- **파일 초기화**: 파일이 존재하지 않는 경우, 애플리케이션 실행 시 자동으로 빈 파일을 생성합니다.
- **동기화 (syncToFile)**: 
  - 메모리 저장소(`storage`)의 최신 데이터를 CSV 파일 형식에 맞춰 파일에 기록합니다.
  - 파일 기록 시 `FileLock`을 사용하여 데이터 무결성을 보장합니다.
  - 쉼표가 포함된 필드(예: `title`, `description`)는 큰따옴표(`"`)로 감싸서 저장합니다.
  - **코드 힌트**: `RandomAccessFile`과 `FileChannel`을 사용하여 락을 획득할 수 있습니다.

#### C. CsvTodoParser의 파싱 로직
- **정규표현식**: CSV의 각 필드를 나눌 때, 큰따옴표 안의 쉼표를 무시하기 위해 아래와 같은 정규표현식을 활용할 수 있습니다.
  ```java
  String[] parts = line.split(",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)");
  ```
- **데이터 변환**: 파싱된 문자열을 `Long.parseLong()`, `LocalDate.parse()`, `TodoStatus.fromString()` 등을 이용해 객체의 필드 타입에 맞게 변환합니다. 따옴표로 감싸진 필드는 따옴표를 제거해야 합니다.

### 4. 예외 처리 및 고려사항
- **예외 관리**: 파일 입출력 실패 시 `UncheckedIOException` 등을 던지거나 로그(`Logger`)를 남겨 사용자에게 명확한 피드백을 제공합니다.
- **동시성 제어**: `ConcurrentHashMap`과 `FileLock`을 활용하여 여러 스레드나 프로세스의 동시 접근으로부터 데이터를 보호합니다.
- **성능 최적화**: 
  - 파일 쓰기 시 `BufferedWriter`를 사용하여 효율적인 입출력을 수행합니다.
  - 매번 파일을 전체 읽는 대신 메모리 저장소를 활용하여 조회 성능을 높입니다.

### 5. 생각해보기: 파일 기반 영속화의 한계
파일을 직접 사용하여 데이터를 저장하고 관리하는 방식은 간단하지만, 실제 서비스 운영 환경에서는 여러 한계가 있습니다. 다음 문제점들에 대해 고민해보고, 이를 어떻게 해결할 수 있을지 생각해보세요.

- **데이터 무결성(Data Integrity)**: 갑작스러운 시스템 종료나 오류 발생 시 파일이 손상될 가능성은 없을까요?
- **동시성(Concurrency)**: 여러 사용자가 동시에 데이터를 수정하려 할 때, 파일 락만으로 완벽하게 제어할 수 있을까요?
- **성능(Performance)**: 데이터가 수만, 수십만 건으로 늘어난다면 파일을 매번 읽고 쓰는 방식이 효율적일까요? 특정 조건의 데이터를 찾기 위해 전체 파일을 탐색하는 성능 문제는 어떻게 해결할까요?
- **확장성 및 복잡도**: 데이터 구조가 복잡해지거나 여러 테이블 간의 관계를 표현해야 한다면 파일 시스템만으로 충분할까요?