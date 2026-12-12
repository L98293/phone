# @Phone
[![Maven Central](https://img.shields.io/maven-central/v/io.github.l98293/phone)](https://central.sonatype.com/artifact/io.github.l98293/phone)<br/>
Kotlin/Java Bean Validation annotation for validating phone numbers with libphonenumber<br/>
Supports Spring Boot 3.x.x and 4.x.x<br>

### Verified Versions
Java: 17, 21<br/>
Kotlin: 1.9.25, 2.3.21<br/>
Spring Boot: 3.5.16, 4.1.2

---
## Overview
[한국어 번역본](README.ko-kr.md)<br/>
[中文翻译版](README.zh-cn.md)<br/>

This is an annotation that validates phone number formats for the corresponding country using ISO 3166-1.
Usage is as follows:

Declare `@Phone` and specify the region. Optionally narrow the accepted number formats and phone types.
Both `format` and `type` accept multiple values and default to `ANY`.

```kotlin
@Phone(region = Region.US)                                  // any format, any type
@Phone(region = Region.US, format = [Format.LOCAL])         // local format only
@Phone(region = Region.US, format = [Format.PLUS, Format.LOCAL], type = [PhoneType.TOLL_FREE])
```

The number formats are as follows (US examples):
```kotlin
Format.PLUS         // Includes country code with + (+1 650-253-0000)
Format.IDD          // Includes the international dialing prefix (011 1 650-253-0000)
Format.WITHOUT_PLUS // Includes country code without + (1 650-253-0000)
Format.LOCAL        // Local number format (650-253-0000)
Format.ANY          // Covers all of the above cases
```

The phone types are as follows (US examples):
```kotlin
PhoneType.MOBILE     // Mobile number (650-253-0000)
PhoneType.FIXED_LINE // Landline number (650-253-0000)
PhoneType.TOLL_FREE  // Toll-free number (800-555-0199)
PhoneType.ANY        // All types
```
In the US and Canada, mobile and landline numbers share the same ranges, so such numbers match both `MOBILE` and `FIXED_LINE`.<br/>
Phone types are detected from libphonenumber metadata for each region. Only the number format is checked, not whether the number is in service.<br/>
It also supports numbers with or without hyphens (-).

Translated by Claude and Grok. If you find any issues with the translation, please let us know.

---

## Gradle
### build.gradle.kts
```kotlin
repositories {
    mavenCentral()
}

dependencies {
    implementation("io.github.l98293:phone:3.0.0")
}
```

### build.gradle
```groovy
repositories {
    mavenCentral()
}

dependencies {
    implementation 'io.github.l98293:phone:3.0.0'
}
```

## Maven
### pom.xml
```xml
<dependency>
    <groupId>io.github.l98293</groupId>
    <artifactId>phone</artifactId>
    <version>3.0.0</version>
</dependency>
```
---

### example
```kotlin
@field:NotBlank
@field:Phone(region = Region.KR, format = [Format.LOCAL], type = [PhoneType.MOBILE])
val phone: String
```
```java
@NotBlank
@Phone(region = Region.US, format = Format.PLUS)
private String phone;
```

## Migrating from 2.x to 3.0.0
`format` is now an array. In Kotlin, wrap the value in brackets:
```kotlin
// 2.x
@Phone(region = Region.KR, format = Format.PLUS)
// 3.0.0
@Phone(region = Region.KR, format = [Format.PLUS])
```
Java code does not need to change, because Java accepts a single value for an array attribute.