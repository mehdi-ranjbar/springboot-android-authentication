package com.example.mehdi.data.networking

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import io.ktor.client.plugins.cookies.CookiesStorage
import io.ktor.http.Cookie
import io.ktor.http.CookieEncoding
import io.ktor.http.Url
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

val Context.datastore by preferencesDataStore(name = "auth_cookie_prefs")
class DataStoreCookieStorage (
    private val context: Context
): CookiesStorage{

    val mutex = Mutex()
    val tokenKey = stringPreferencesKey(name = "access_token")

    override suspend fun get(requestUrl: Url): List<Cookie> {
        return mutex.withLock {
            val token = context.datastore.data.map { preferences ->
                preferences[tokenKey]
            }.first()
            if (!token.isNullOrBlank()){
                listOf(
                    Cookie(
                        name= "access_token",
                        value = token,
                        encoding = CookieEncoding.RAW,
                        path = "/",
                        domain = requestUrl.host
                    )
                )
            } else{
                emptyList()
            }
        }
    }

    override suspend fun addCookie(requestUrl: Url, cookie: Cookie) {
        if (cookie.name == "access_token"){
            mutex.withLock {
                val isExpired =  (cookie.maxAge !=null && cookie.maxAge!! <=0 && cookie.value.isBlank())
                context.datastore.edit { preferences ->
                    if (isExpired){
                        preferences.remove(tokenKey)
                    } else {
                        preferences[tokenKey] = cookie.value
                    }
                }
            }
        }
    }

    override fun close() {
    }
}