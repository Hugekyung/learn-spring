# Learn — NestJS → Spring 전환 프로젝트 (Step 0)

## 개요
- 목표: 단일 Spring Boot 프로젝트를 단계별로 확장하면서 도메인 단위로 구조/관례/운영을 체득합니다.
- 공통 규칙:
  - 패키지: `com.example.learn` 하위 도메인 패키지 분리(`common`, `hello`, `health`, ...)
  - 문서: `docs/<domain>/README.md`
  - 생성자 주입만 사용, Controller는 얇게, 예외/응답 포맷 표준화

## 로컬 실행(도커 없이)
1) JDK 21 설치 후, 아래 명령 실행
```
./gradlew bootRun
```
2) 확인
```
GET http://localhost:8080/api/hello
GET http://localhost:8080/api/health
```

## 프로젝트 구조(요약)
```
src/main/java/com/example/learn
 ├─ common
 │   ├─ api (공통 응답)
 │   ├─ error (에러코드/예외)
 │   └─ web/logging (글로벌 예외, requestId 필터)
 ├─ hello (Hello API)
 └─ health (Health API)

src/main/resources
 ├─ application.properties
 └─ logback-spring.xml (requestId 포함 로깅)

docs
 ├─ README.md (프로젝트 개요/실행/구조)
 └─ common/README.md (응답/에러/로깅 규칙)
```

## Step 0 산출물 체크
- [x] Gradle + Java 21 프로젝트
- [x] 패키지/폴더 구조 초안
- [x] 공통 응답 포맷 + 글로벌 예외 처리
- [x] 로깅 기본 세팅 + requestId(MDC)
- [x] docs/ 구조 + 개요 문서
- [x] Hello API + Health API
- [x] 로컬 실행 가이드

