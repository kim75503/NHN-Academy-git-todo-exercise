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


