# 추가구현1 - Maven 실행 가능한 JAR 파일 생성하기

## Maven Shade Plugin 소개

Maven Shade Plugin은 프로젝트와 모든 의존성을 포함한 단일 실행 가능한 JAR 파일("uber-jar" 또는 "fat-jar")을 생성하는 도구입니다. 이 플러그인은 다음과 같은 기능을 제공합니다:

- 모든 프로젝트 의존성을 하나의 JAR에 패키징
- 리소스 파일 병합
- 메인 클래스 지정 가능
- 의존성 충돌 해결


## 실행 요구사항

실행 가능한 JAR 파일을 생성하고 실행하기 위해 다음 조건이 충족되어야 합니다:

1. Main 클래스가 지정되어 있어야 함
2. 모든 의존성이 올바르게 패키징되어야 함
3. MANIFEST.MF 파일에 Main-Class가 정의되어 있어야 함
4. `java -jar todo.jar` 명령으로 실행 가능해야 함


## Maven Shade Plugin 설정 방법

실행 가능한 JAR 파일을 생성하기 위해 아래와 같이 `pom.xml`에 Maven Shade Plugin을 설정해야 합니다. `mainClass` 부분에는 실제 프로젝트의 메인 클래스 경로를 입력하세요.

```xml
<project>
    ...
    <build>
        <plugins>
            <plugin>
                <groupId>org.apache.maven.plugins</groupId>
                <artifactId>maven-shade-plugin</artifactId>
                <version>3.5.1</version>
                <executions>
                    <execution>
                        <phase>package</phase>
                        <goals>
                            <goal>shade</goal>
                        </goals>
                        <configuration>
                            <transformers>
                                <transformer implementation="org.apache.maven.plugins.shade.resource.ManifestResourceTransformer">
                                    <mainClass>com.nhnacademy.todo.App</mainClass>
                                </transformer>
                            </transformers>
                        </configuration>
                    </execution>
                </executions>
            </plugin>
        </plugins>
    </build>
    ...
</project>
```

## 실습 단계

1. `pom.xml`에 위 설정을 추가합니다. (이미 설정되어 있다면 내용을 확인합니다.)
2. 터미널에서 `mvn clean package` 명령을 실행합니다.
3. `target` 디렉토리에 생성된 `todo-1.0-SNAPSHOT.jar` (또는 설정된 이름) 파일을 확인합니다.
4. `java -jar target/todo-1.0-SNAPSHOT.jar` 명령으로 프로그램이 정상 동작하는지 확인합니다.

## Reference
- [Maven Shade Plugin 공식 문서](https://maven.apache.org/plugins/maven-shade-plugin/)
- [Maven Shade Plugin 사용 가이드](https://maven.apache.org/plugins/maven-shade-plugin/usage.html)
- [Maven Shade Plugin 예제](https://maven.apache.org/plugins/maven-shade-plugin/examples/executable-jar.html)