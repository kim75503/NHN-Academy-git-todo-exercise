# 추가 구현 4 - 목록 정렬 기능 추가

이 문서는 할 일 목록을 볼 때 사용자가 원하는 기준에 맞춰 순서를 바꾸는 **정렬(Sorting)** 기능을 추가하는 과정을 안내합니다. 자바에서 데이터를 정렬하는 다양한 방법과 최신 기술인 `Stream API`를 배울 수 있습니다.

---

## 1. 정렬 기능 (Sorting)
목록을 단순히 저장된 순서가 아니라, 마감일이나 제목 순서대로 보기 좋게 정렬합니다.

### 구현 내용 (요구사항)
*   **서비스 기능 확장**: `TodoService`에 다양한 정렬 기준에 따라 목록을 반환하는 기능을 추가합니다.
    *   **마감일순 정렬**: 마감일이 가장 가까운 항목부터 출력 (오름차순).
    *   **ID순 정렬**: 등록된 번호 순서대로 출력 (오름차순).
    *   **역순 정렬**: 최신 마감일 또는 가장 최근에 등록된 번호부터 출력 (내림차순).
*   **화면 인터페이스 반영**: `App` 클래스의 목록 조회(Menu 2) 시 정렬 기준을 선택할 수 있도록 사용자 인터페이스를 개선합니다.

### 주요 학습 포인트
1.  **정렬 기준 정의 (`Comparator`)**:
    *   `Comparator.comparing()` 메서드를 사용하여 직관적으로 정렬 조건을 만드는 법을 배웁니다.
2.  **Stream API 활용**:
    *   `stream().sorted()`를 사용하여 원본 데이터를 유지하면서 정렬된 복사본 리스트를 생성하는 법을 익힙니다.
3.  **코드 간결화 (람다와 메서드 참조)**:
    *   `todo -> todo.getDueDate()` 대신 `Todo::getDueDate`와 같이 메서드 참조를 사용하여 코드를 가독성 있게 작성합니다.

### 상세 가이드 (힌트)
*   **마감일순**: `Comparator.comparing(Todo::getDueDate)`
*   **ID순**: `Comparator.comparing(Todo::getId)`
*   **내림차순**: `Comparator.comparing(...).reversed()`
*   **복합 정렬**: `Comparator.comparing(...).thenComparing(...)` (예: 마감일이 같으면 제목순)

---

## 2. 실습 단계
1.  **서비스 인터페이스 수정**: `TodoService.java`에 `findAllSorted(Comparator<Todo> comparator)`와 같은 메서드를 정의합니다.
2.  **서비스 구현**: `DefaultTodoService.java`에서 Stream API를 사용하여 정렬된 리스트를 반환하도록 구현합니다.
    ```java
    return todoRepository.findAll().stream()
            .sorted(comparator)
            .collect(Collectors.toList());
    ```
3.  **사용자 입력 처리**: `App.java`의 목록 조회 부분에서 "1. 마감일순, 2. 번호순" 등의 선택지를 제공합니다.
4.  **연결**: 선택된 옵션에 따라 적절한 `Comparator`를 `TodoService`에 전달하고 결과를 출력합니다.
5.  **검증**: 서로 다른 날짜와 ID를 가진 데이터를 등록한 후, 정렬 옵션에 따라 목록이 올바르게 출력되는지 확인합니다.

---

### 학습 팁
*   정렬하는 코드를 데이터 저장소(Repository)에 두는 것이 좋을까요, 아니면 비즈니스 로직(Service)에 두는 것이 좋을까요? 각각의 장단점을 생각해 보세요.
*   새로운 정렬 기준(예: 제목순)이 나중에 추가되어도 기존 코드를 거의 고치지 않도록 설계해 보세요.
