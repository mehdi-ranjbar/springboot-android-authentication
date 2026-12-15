package com.example.mehdi.core.data

import android.content.Context
import android.util.Log
import com.example.mehdi.data.networking.DataStoreCookieStorage
import io.ktor.client.HttpClient
import io.ktor.client.engine.HttpClientEngine
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.cookies.HttpCookies
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.Logging
import io.ktor.http.ContentType
import io.ktor.http.contentType
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object HttpClientFactory {
    fun create(
        engin : HttpClientEngine,
        context: Context
    ): HttpClient {
        return HttpClient(engin){

           install(HttpCookies){
               storage = DataStoreCookieStorage(context = context.applicationContext)
           }

            install(ContentNegotiation){
                json(
                    json = Json {
                        ignoreUnknownKeys = true
                    }
                )
            }
            install(HttpTimeout){
                socketTimeoutMillis=20_000L
                requestTimeoutMillis=20_000L
            }

            install(Logging){
                logger = object : Logger {
                    override fun log(message: String) {
                        print(message)
                        Log.e("KTOR_HTTP",message)
                    }
                }
                level= LogLevel.ALL
            }
            defaultRequest {
                contentType(ContentType.Application.Json)
            }
        }
    }
}