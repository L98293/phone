[뒤로가기](README.md)<br/>

ISO 3166-1를 이용해서 해당 국가의 전화번호 형식의 유효성을 검증할 수 있는 어노테이션 입니다.

사용방법은 아래와 같습니다.

`@Phone`을 선언하고 지역을 지정하면 됩니다. 필요에 따라 전화번호 형식과 종류를 지정할 수 있습니다.
`format`과 `type`은 배열을 지원하며, 지정하지 않았을 때 기본값은 `ANY`입니다.

```kotlin
@Phone(region = Region.KR)                                  // 모든 형식, 모든 종류
@Phone(region = Region.KR, format = [Format.LOCAL])         // 현지 번호 형식만
@Phone(region = Region.KR, format = [Format.PLUS, Format.LOCAL], type = [PhoneType.MOBILE])
```

지원되는 번호 형식입니다.
```kotlin
Format.PLUS         // 국가코드 포함 (+82 10-1234-5678)
Format.IDD          // 국제전화 식별번호 포함 (001 82 10-1234-5678)
Format.WITHOUT_PLUS // + 없이 국가코드 포함 (82 10-1234-5678)
Format.LOCAL        // 현지 번호 형식 (010-1234-5678)
Format.ANY          // 위 모든 경우 포함
```

지원되는 전화번호 종류입니다.
```kotlin
PhoneType.MOBILE     // 휴대전화 번호 (010-1234-5678)
PhoneType.FIXED_LINE // 유선전화 번호 (02-123-4567)
PhoneType.TOLL_FREE  // 수신자 부담 번호 (080-123-4567)
PhoneType.ANY        // 모든 종류
```
전화번호 종류는 libphonenumber의 국가별 데이터로 판별합니다. 번호 형식만 검사하며, 실제로 개통된 번호인지는 확인하지 않습니다.<br/>
하이픈(-)을 포함하거나, 포함하지 않는 경우에도 사용 가능합니다.