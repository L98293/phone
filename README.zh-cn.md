[返回](README.md)<br/>

这是一个基于 ISO 3166-1 国家/地区代码，用于验证对应国家电话号码格式的注解。
使用方法如下：

声明 `@Phone` 并指定国家/地区即可。如有需要，还可以限定允许的号码格式和号码类型。
`format` 和 `type` 都可以填写多个值，默认值均为 `ANY`。

```kotlin
@Phone(region = Region.CN)                                  // 所有格式、所有类型
@Phone(region = Region.CN, format = [Format.LOCAL])         // 仅本地号码格式
@Phone(region = Region.CN, format = [Format.PLUS, Format.LOCAL], type = [PhoneType.MOBILE])
```

号码格式如下（以中国号码为例）：
```kotlin
Format.PLUS         // 带 + 号的国家代码（+86 138 0013 8000）
Format.IDD          // 带国际冠码（00 86 138 0013 8000）
Format.WITHOUT_PLUS // 不带 + 号的国家代码（86 138 0013 8000）
Format.LOCAL        // 本地号码格式（138 0013 8000）
Format.ANY          // 包含以上所有格式
```

号码类型如下（以中国号码为例）：
```kotlin
PhoneType.MOBILE     // 手机号码（138 0013 8000）
PhoneType.FIXED_LINE // 固定电话（010-1234-5678）
PhoneType.TOLL_FREE  // 免费电话（800-810-8888）
PhoneType.ANY        // 所有类型
```
号码类型根据 libphonenumber 各国家/地区的元数据判断。仅校验号码格式，不校验号码是否实际开通。<br/>
号码中带或不带连字符（-）均可使用。

本文由 Grok 翻译。如发现翻译问题，欢迎告诉我们。