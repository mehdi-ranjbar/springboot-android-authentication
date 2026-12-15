package com.example.training.mehdi.error.exceptions

class TooManyRequestException(
    message : String = "تعداد درخواست‌ها بیش از حد مجاز می‌باشد"
): RuntimeException(message){
}