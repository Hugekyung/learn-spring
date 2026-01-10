# TASK.md — NestJS → Spring 전환 증명 프로젝트

## 목표
- 단일 Spring Boot 프로젝트를 단계별로 확장하면서
    - domain 폴더별로 기능을 추가하고
    - 각 도메인마다 README.md로 "왜/무엇/어떻게" 문서화하고
    - 테스트/운영/성능까지 포함해 "Spring 백엔드 1인분 이상"을 증명한다.

---

## 공통 규칙(전 단계 공통)
- 패키지 구조: `com.example.learn` 아래에 도메인 분리
- 문서 구조: `/docs/<domain>/README.md` 로 도메인 문서 관리
- 코드 규칙:
    - 생성자 주입만 사용
    - Controller는 얇게, 도메인/유즈케이스는 서비스로
    - 예외/응답 포맷 표준화
- 커밋 규칙(권장):
    - chore:, docs:, feat:, refactor:, test:

---

## 단계 0 — 전환 프로젝트 뼈대/규칙 만들기
### 산출물
- [x] 프로젝트 생성(Gradle, Java 21+)
- [x] 패키지/폴더 구조 확정
- [x] 공통 응답 포맷 + 글로벌 예외 처리 추가
- [x] 로깅 기본 세팅 + requestId(MDC) 세팅
- [x] docs/ 구조 만들고 "프로젝트 개요 README" 작성
- [x] Hello API + Health API
- [x] local 실행 가이드(도커 없이)

### docs
- [x] docs/README.md (프로젝트 소개, 실행법, 구조)
- [x] docs/common/README.md (응답/에러 포맷, 로깅)

---

## 단계 1 — Java 실전 문법/패턴을 코드로 고정(유틸/공통)
### 산출물
- [x] 공통 Result/Optional/Exception 사용 패턴 정리
- [x] stream/groupingBy 예제 유틸 추가
- [x] equals/hashCode 예제(엔티티 아닌 VO)
- [x] 테스트: JUnit + AssertJ 기본 세팅 및 예제

### docs
- [x] docs/java/README.md (TS ↔ Java 차이 핵심 정리)

---

## 단계 2 — DI/Configuration/Bean/Proxy 감 잡기
### 산출물
- [ ] @Configuration/@Bean vs @Component 차이 예제
- [ ] 동일 인터페이스 구현체 2개 + @Primary/@Qualifier 예제
- [ ] 순환참조 재현 + 해결(구조 개선) 예제

### docs
- [ ] docs/di/README.md

---

## 단계 3 — Web(MVC) 실무형 API 레이어 구축
### 산출물
- [ ] validation(@Valid) + 커스텀 validator
- [ ] ControllerAdvice 확장(에러코드 표준)
- [ ] springdoc-openapi(swagger) 적용

### docs
- [ ] docs/web/README.md

---

## 단계 4 — DB(JPA) 도입 + 트러블슈팅(N+1 등)
### 산출물
- [ ] Docker로 MySQL 연결 + JPA 설정
- [ ] 엔티티/연관관계 설계
- [ ] N+1 재현 테스트 + 해결(fetch join/EntityGraph)
- [ ] 페이지네이션/정렬 API 2~3개

### docs
- [ ] docs/jpa/README.md

---

## 단계 5 — Transaction/Lock/Idempotency(돈 관련 안전장치)
### 산출물
- [ ] @Transactional 경계/전파/프록시 이슈 예제
- [ ] 낙관락(@Version) 적용 예제
- [ ] Redis 멱등키(요청 중복 방지) 구현 + 부하테스트(간단)

### docs
- [ ] docs/tx/README.md

---

## 단계 6 — Security(JWT + Refresh in Redis)
### 산출물
- [ ] Spring Security FilterChain 기반 JWT 인증
- [ ] refreshToken 회전 + 재사용 감지(옵션)
- [ ] role 기반 인가(@PreAuthorize)

### docs
- [ ] docs/security/README.md

---

## 단계 7 — Messaging(RabbitMQ) + Retry/DLQ
### 산출물
- [ ] RabbitMQ producer/consumer
- [ ] 동시성 제한 + ack 타이밍 안전화
- [ ] retry/backoff + DLQ 라우팅

### docs
- [ ] docs/mq/README.md

---

## 단계 8 — 메인 도메인 확장(Reward/쿠폰/이벤트 보상)
### 산출물
- [ ] reward 도메인 CRUD + 상태머신
- [ ] outbox 패턴(옵션)으로 MQ 정합성 강화
- [ ] 관리자 조회(필터/상태/기간) API

### docs
- [ ] docs/reward/README.md

---

## 단계 9 — 운영/관측/성능(진짜 1인분 증명)
### 산출물
- [ ] structured logging + traceId/requestId
- [ ] micrometer metrics(옵션)
- [ ] HikariCP/JPA batch 튜닝 포인트 정리
- [ ] Testcontainers로 통합테스트(옵션)

### docs
- [ ] docs/ops/README.md
