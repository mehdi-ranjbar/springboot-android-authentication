package com.example.mehdi.core.utils

import com.example.mehdi.core.error.DataError

fun DataError.Remote.toUserFriendlyText(): String {
    return when (this) {
        DataError.Remote.BAD_REQUEST ->
            "اطلاعات ارسالی نامعتبر است. لطفاً ورودی‌ها را بررسی کنید."

        DataError.Remote.UNAUTHORIZE ->
            "دسترسی غیرمجاز است. لطفاً مجدداً وارد شوید."

        DataError.Remote.NOT_FOUND ->
            "موردی یافت نشد."

        DataError.Remote.CONFLICT ->
            "این نام کاربری قبلاً ثبت شده است."

        DataError.Remote.REQUEST_TIMEOUT ->
            "زمان اتصال به پایان رسید. لطفاً مجدداً تلاش کنید."

        DataError.Remote.TOO_MANY_REQUESTS ->
            "تعداد درخواست‌ها بیش از حد مجاز است. لطفاً کمی صبر کنید."

        DataError.Remote.NO_INTERNET ->
            "اتصال اینترنت برقرار نیست. وضعیت شبکه خود را بررسی کنید."

        DataError.Remote.SERVER ->
            "خطایی در سرور رخ داده است. لطفاً دقایقی دیگر تلاش کنید."

        DataError.Remote.SERIALIZATION ->
            "خطا در پردازش اطلاعات دریافتی."

        DataError.Remote.UNKNOWN ->
            "خطای ناشناخته‌ای رخ داد. لطفاً دوباره تلاش کنید."

        DataError.Remote.FORBIDDEN ->
            "اجازهٔ دسترسی به این بخش را ندارید."
    }
}
