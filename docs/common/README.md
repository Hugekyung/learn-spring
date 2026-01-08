# Common — 응답/에러 포맷, 로깅

## 응답 포맷(ApiResponse)
- 모든 API는 공통 래퍼 `ApiResponse<T>`를 사용합니다.
```json
{
  "success": true,
  "code": "OK",
  "message": "success",
  "data": { "message": "Hello, world!" },
  "timestamp": "2026-01-05T12:34:56.789+09:00"
}
```
- 에러 응답 예시
```json
{
  "success": false,
  "code": "VALIDATION_ERROR",
  "message": "Validation failed",
  "timestamp": "2026-01-05T12:34:56.789+09:00"
}
```

## 에러/예외 처리
- `ErrorCode` enum: 상태코드/코드/기본메시지 보유(`VALIDATION_ERROR`, `NOT_FOUND`, `BUSINESS_ERROR`, `INTERNAL_ERROR`)
- `BusinessException`: 도메인 규칙 위반 시 던짐
- `GlobalExceptionHandler`:
  - `BusinessException` ⇒ 해당 `ErrorCode`로 변환
  - `MethodArgumentNotValidException` ⇒ `VALIDATION_ERROR`
  - 그 외 `Exception` ⇒ `INTERNAL_ERROR`

## 로깅 + requestId(MDC)
- `RequestIdFilter`가 요청 헤더 `X-Request-Id`를 읽어 MDC에 저장(없으면 UUID 생성)하고 응답 헤더로 반환
- `logback-spring.xml` 패턴에 `%X{requestId}` 포함
- 예시 로그
```
2026-01-05 12:34:56.789 [main] INFO  [c8f3b8f7-...] c.e.l.hello.HelloController - processing hello
```

