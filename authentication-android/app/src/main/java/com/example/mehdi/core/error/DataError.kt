package com.example.mehdi.core.error

sealed interface DataError: Error {
    enum class Remote : DataError{
        REQUEST_TIMEOUT,
        TOO_MANY_REQUESTS,
        NO_INTERNET,
        SERVER,
        SERIALIZATION,
        UNKNOWN,
        UNAUTHORIZE,
        NOT_FOUND,
        BAD_REQUEST,
        CONFLICT,

        FORBIDDEN
    }

    enum class Local: DataError {
        DISK_FULL,
        UNKNOWN
    }
}