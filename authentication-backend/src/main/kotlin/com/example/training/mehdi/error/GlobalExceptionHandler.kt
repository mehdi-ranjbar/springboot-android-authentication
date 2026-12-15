package com.example.training.mehdi.error

import com.example.training.mehdi.error.exceptions.BadRequestException
import com.example.training.mehdi.error.exceptions.ConflictException
import com.example.training.mehdi.error.exceptions.InSufficientStockException
import com.example.training.mehdi.error.exceptions.TooManyRequestException
import com.example.training.mehdi.error.exceptions.UnAuthorizeRequestException
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice
import java.util.TooManyListenersException

@RestControllerAdvice
class GlobalExceptionHandler {


    @ExceptionHandler(InSufficientStockException::class)
    fun handleInSufficientStock(ex : InSufficientStockException): ResponseEntity<ApiErrorResponse>{
        val errorBody = ApiErrorResponse(
            status = HttpStatus.BAD_REQUEST.value(),
            error = "INSUFFICIENT_STOCK",
            message = ex.message ?: "موجودی انبار برای این کالا کافی نیست"
        )
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorBody)
    }

    @ExceptionHandler(NoSuchElementException::class)
    fun handleNotFound(ex : NoSuchElementException) : ResponseEntity<ApiErrorResponse>{
        val errorBody = ApiErrorResponse(
            status = HttpStatus.NOT_FOUND.value(),
            error = "RESOURCE_NOT_FOUND",
            message = ex.message ?: "آیتم مورد نظر یافت نشد"
        )
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorBody)
    }

    @ExceptionHandler(Exception::class)
    fun handleGenericException(ex : Exception) : ResponseEntity<ApiErrorResponse>{
        ex.printStackTrace()
        val errorBody = ApiErrorResponse(
            status = HttpStatus.INTERNAL_SERVER_ERROR.value(),
            error = "INTERNAL_SERVER_ERROR",
            message = " خطای غیرمنتظره در سرور رخ داده ${ex.message}"
        )
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorBody)
    }

    @ExceptionHandler(TooManyRequestException::class)
    fun handleTooManyRequest(ex : TooManyRequestException) : ResponseEntity<ApiErrorResponse>{
        val errorBody = ApiErrorResponse(
            status = HttpStatus.TOO_MANY_REQUESTS.value(),
            error = "TOO_MANY_REQUESTS",
            message = ex.message ?: "تعداد درخواست‌ها بیش از حد‌ مجاز می‌باشد"
        )
        return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS).body(errorBody)
    }

    @ExceptionHandler(UnAuthorizeRequestException::class)
    fun handleUnAuthorizeRequest( ex : UnAuthorizeRequestException) : ResponseEntity<ApiErrorResponse>{
        val errorBody = ApiErrorResponse(
            status = HttpStatus.UNAUTHORIZED.value(),
            error = "UNAUTHORIZED",
            message = ex.message ?: "دسترسی غیر مجاز",
        )
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(errorBody)
    }

    @ExceptionHandler(BadRequestException::class)
    fun handleBadRequest(ex : BadRequestException) : ResponseEntity<ApiErrorResponse>{
        val errorBody = ApiErrorResponse(
            status = HttpStatus.BAD_REQUEST.value(),
            error = "BAD_REQUEST",
            message = ex.message ?: "درخواست اشتباه است",
        )
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorBody)
    }

    @ExceptionHandler(ConflictException::class)
    fun handleConflictException(ex: ConflictException): ResponseEntity<ApiErrorResponse>{
        val errorBody = ApiErrorResponse(
            status = HttpStatus.CONFLICT.value(),
            error = "CONFLICT",
            message = "این مورد قبلاً وجود دارد.",
        )
        return ResponseEntity.status(HttpStatus.CONFLICT).body(errorBody)
    }
}