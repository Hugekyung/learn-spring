# DI 입문 — 스프링 빈, 구성, 프록시, @Primary/@Qualifier, 순환참조

이 문서는 “스프링 DI를 처음 접하는 사람”을 위한 아주 기초적인 설명과 손으로 확인하는 실습으로 구성되어 있습니다. 모르면 넘어가지 말고, 아래 순서대로 호출해 보면서 감을 잡으세요.

## 0. 먼저 개념부터(용어 5개로 끝내기)
- IoC(Container): 객체를 직접 new 하지 않고 “스프링 컨테이너”가 생성/보관/주입한다.
- Bean(빈): 컨테이너가 관리하는 객체(=스프링이 만들어 등록한 인스턴스).
- DI(주입): 필요한 객체(빈)를 생성자 등으로 넣어주는 것. “new” 대신 컨테이너가 대신 연결.
- @Component: 클래스를 자동 스캔하여 빈으로 등록(묵시적 등록).
- @Configuration/@Bean: 자바 코드로 빈을 명시적으로 정의(명시적 등록).

- 언제 @Component? → 간단한 서비스/리포지토리 등 일반 빈. 
- 언제 @Configuration/@Bean? → 생성 로직 제어가 필요하거나 외부 라이브러리 객체를 빈으로 등록할 때.

## 1. 빈 등록 방법 비교(@Component vs @Configuration/@Bean)
- @Component
  - 장점: 간단, 자동 스캔
  - 단점: 생성 파라미터/설정이 유연하지 않은 경우가 있음
- @Configuration + @Bean
  - 장점: 메서드로 생성 과정을 명확히 통제 가능, 이름 명시 가능
  - 주의: 같은 @Configuration 안에서 @Bean 메서드끼리 서로 호출할 때 “프록시 동작 여부”가 결과를 바꾼다(proxyBeanMethods)

코드 위치(예제)
- 자동 등록: `com.example.learn.di.multi.*`의 `@Component`, `@Service`
- 명시 등록: `com.example.learn.di.configdemo.*`의 `@Configuration`, `@Bean`

## 2. @Configuration(proxyBeanMethods) — 왜 “프록시”가 중요한가
상황: 한 @Configuration 클래스 안에서 A 빈을 만들고, B 빈에서 A 빈을 메서드로 호출해 주입한다고 해봅시다.

- proxyBeanMethods=true(기본값): @Bean 메서드 호출이 컨테이너를 통해 이뤄져 “항상 같은 싱글톤”을 돌려줍니다.
- proxyBeanMethods=false(lite): 메서드 직접 호출이 되므로 “새로운 객체”가 생길 수 있습니다.

실습
1) 서버 실행 후 호출: GET `/api/di/config`
2) 응답에서 확인
   - `proxiedSameInstance`가 true → 같은 인스턴스(싱글톤) 유지
   - `liteSameInstance`가 false → 서로 다른 인스턴스(새로 생성)

관련 코드
- `ProxiedConfig`(true) / `LiteConfig`(false)
- `Counter`, `UsesCounter`

왜 중요할까?
- “싱글톤 가정”으로 설계했는데, lite 모드에서 내부 메서드 호출로 새 인스턴스를 계속 만들면 버그/성능 문제가 생길 수 있음.
- 기본은 true(안전). 특수한 성능/순환 의존 해결 등을 위해 false를 선택할 때는 의도를 문서화하세요.

## 3. 동일 인터페이스 여러 구현체 — @Primary/@Qualifier
문제: `Formatter` 구현체가 2개(대문자/소문자). 스프링은 어느 것을 주입해야 할까?

해결
- 기본값 하나 지정: 구현체 중 하나에 `@Primary`(가장 자주 쓰는 구현을 기본으로).
- 특정 구현 지목: 주입 지점에서 `@Qualifier("beanName")`로 정확히 지칭.

실습
- GET `/api/di/format/default?text=AbC` → `LowercaseFormatter`(@Primary)로 `abc`
- GET `/api/di/format/upper?text=AbC` → `UppercaseFormatter`(@Qualifier("upperFormatter"))로 `ABC`

관련 코드
- `Formatter` 인터페이스
- `LowercaseFormatter`(@Primary), `UppercaseFormatter`(@Component("upperFormatter"))
- `FormatServiceDefault`(기본 주입), `FormatServiceUpper`(@Qualifier 주입)

자주 나는 에러와 대처
- “expected single matching bean but found 2” → 구현체가 2개인데 @Primary나 @Qualifier가 없음. 둘 중 하나 추가.
- “No qualifying bean” → 빈 이름 오타 혹은 @Component/@Bean 등록 누락. 패키지 스캔 경로와 빈 이름 점검.

## 4. 순환참조(Circular Dependency) — 왜 생기고 어떻게 없애나
문제: A가 B를 생성자 주입, B가 A를 생성자 주입 → 서로 동시에 필요 → 부팅 실패.

데모
- 재현용(실패): `com.example.learn.di.circular.broken.ServiceA/B`
  - 실행: `-Dspring.profiles.active=di-circular-broken`
- 해결용(성공): `com.example.learn.di.circular.resolved.*`
  - 방향 재설계: `AService -> BPort(인터페이스)` 한 방향만 의존, 실제 구현은 `BService`가 BPort 구현

해결 전략(우선순위 순)
1) 의존 방향 바꾸기(포트/어댑터로 분리) — 가장 권장, 테스트/확장성 有.
2) 리팩토링으로 공통 의존을 제3의 서비스/유즈케이스로 추출.
3) 부득이하면 한쪽을 `@Lazy`로 지연 주입(회피책). 단, 런타임 순서 의존이 남아 설계가 불안정할 수 있음.

자주 보는 예외와 힌트
- `BeanCurrentlyInCreationException`: 순환참조 가능성. 생성자 의존을 도표로 그려보며 방향을 끊으세요.

## 5. 손으로 따라하는 전체 흐름(요약)
1) 프록시 차이 확인: GET `/api/di/config` → true/false 확인
2) 다중 구현 주입 확인:
   - GET `/api/di/format/default?text=AbC` → `abc`
   - GET `/api/di/format/upper?text=AbC` → `ABC`
3) 순환참조 재현(실패 예상): 프로파일 `di-circular-broken`로 실행
4) 기본 프로파일로 정상 기동: 해결 구조(`AService -> BPort`) 확인

## 6. 다음 단계로(이해 체크리스트)
- [ ] @Component vs @Configuration/@Bean을 언제 쓰는지 말로 설명할 수 있다.
- [ ] proxyBeanMethods=true/false의 차이를 내 코드로 재현하고 결과를 해석할 수 있다.
- [ ] @Primary와 @Qualifier의 역할/차이를 설명하고, 다중 구현 충돌을 해결할 수 있다.
- [ ] 순환참조를 포트/어댑터로 끊는 리팩토링 아이디어를 제시할 수 있다.

## 7. 소스 맵
- `com.example.learn.di.configdemo.*` — @Configuration(proxyBeanMethods) 데모
- `com.example.learn.di.multi.*` — @Primary/@Qualifier 데모
- `com.example.learn.di.circular.*` — 순환참조 재현/해결 예제

## 8. 다이어그램(ASCII)

1) 전반 DI 흐름(@Primary/@Qualifier)
```
Client -> DiDemoController
            |                 
            |-- /format/default --> FormatServiceDefault -----> LowercaseFormatter (@Primary)
            |
            \-- /format/upper   --> FormatServiceUpper(@Qualifier("upperFormatter")) -> UppercaseFormatter
```

2) @Configuration(proxyBeanMethods) 차이
```
ProxiedConfig (proxyBeanMethods=true)
  proxiedUsesCounter() --calls--> proxiedCounter()  ==> 컨테이너 반환(같은 싱글톤)
                                  [same instance]

LiteConfig (proxyBeanMethods=false)
  liteUsesCounter() --calls--> liteCounter()       ==> 메서드 직접 호출(새 인스턴스)
                                  [different instances]
```

3) 순환참조 재현 vs 해결
```
[Broken - di-circular-broken]
ServiceA <-----> ServiceB    (서로 생성자 주입)  => 부팅 실패

[Resolved]
AService ----> BPort <----- BService(implements BPort)
      (인터페이스만 의존)      (구현은 한 방향)
```
