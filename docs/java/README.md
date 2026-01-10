# Java — 실전 문법/패턴 요약 (TS ↔ Java)

## 핵심 차이
- Null vs Undefined: Java는 `null`만 존재. NPE 방지를 위해 `Optional<T>` 또는 도메인 기본값 사용 권장.
- 예외: Java는 체크/언체크 예외. 실무에선 런타임(언체크) 중심으로 도메인 예외(`BusinessException`) 표준화.
- 제네릭: 타입 소거(type erasure). 런타임 리플렉션 시 제네릭 정보가 제한적.
- 함수형: 람다/스트림 제공. 부수효과 없는 `map/flatMap/filter/groupingBy` 패턴 선호.
- 레코드: `record`로 불변 DTO/VO 표현. 도메인 규칙이 필요하면 클래스로 캡슐화.

## Optional 사용 패턴
- Controller/Service 경계에서 `Optional<T>` 반환은 지양(호출자가 분기 책임). 도메인 내부에서 존재/부재 표현에 사용.
- 즉시 소모: `orElse`, `orElseGet`, `orElseThrow()`를 통해 빠르게 값/예외로 전개.
- 유틸: `Optionals.orThrow(opt, ErrorCode, message)`로 도메인 예외 전환.

## Result 패턴
- 실패를 값으로 다루고 싶을 때 `Result<T>` 사용.
  - `Result.success(value)` / `Result.failure(code, message)`
  - `map/flatMap`으로 조합, `orThrow()`로 최종 예외 변환
  - `fromOptional(Optional, code, message)`로 Optional → Result 전환

## Stream/groupingBy 예제
- `StreamsUtil.countByInitial(List<String>)`: 첫 글자 기준 개수 집계
- `StreamsUtil.sumByCategory(List<Item>)`: 카테고리 합계
- `StreamsUtil.topCategories(List<Item>, n)`: 합계 기준 내림차순 Top-N

## equals/hashCode (VO)
- 엔티티가 아닌 값 객체(VO)는 불변으로 만들고, **동등성은 값 기반**으로 정의.
- 예시: `Email`은 `trim + lower-case`로 정규화 후 `equals/hashCode`는 `value`만 비교.

## 샘플 위치
- `com.example.learn.common.result.Result`
- `com.example.learn.common.util.Optionals`
- `com.example.learn.common.util.StreamsUtil`
- `com.example.learn.common.vo.Email`
- 테스트: `src/test/java/com/example/learn/common/**`
