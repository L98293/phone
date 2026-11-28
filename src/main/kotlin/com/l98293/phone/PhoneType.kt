package com.l98293.phone

import com.google.i18n.phonenumbers.PhoneNumberUtil.PhoneNumberType

enum class PhoneType {
    MOBILE,
    FIXED_LINE,
    TOLL_FREE,
    ANY;

    // all comment examples are written for Korea
    fun matches(phoneNumberType: PhoneNumberType) = when(this) {
        MOBILE -> // e.g. 010-1234-5678, mobile(휴대전화번호, 手机号码)
            phoneNumberType == PhoneNumberType.MOBILE || phoneNumberType == PhoneNumberType.FIXED_LINE_OR_MOBILE
        FIXED_LINE -> // e.g. 02-123-4567, landline(유선전화번호, 固定电话)
            phoneNumberType == PhoneNumberType.FIXED_LINE || phoneNumberType == PhoneNumberType.FIXED_LINE_OR_MOBILE
        TOLL_FREE -> // e.g. 080-123-4567, free for the caller(수신자부담전화, 免费电话)
            phoneNumberType == PhoneNumberType.TOLL_FREE
        ANY -> // all types(모든형식, 所有形式)
            true
    }
}