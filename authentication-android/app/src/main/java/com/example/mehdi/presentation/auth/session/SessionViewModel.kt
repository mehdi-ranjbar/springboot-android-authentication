package com.example.mehdi.presentation.auth.session

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mehdi.core.error.DataError
import com.example.mehdi.core.error.onError
import com.example.mehdi.core.error.onSuccess
import com.example.mehdi.domain.repository.MainRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SessionViewModel(
    val repository: MainRepository
): ViewModel(){

    private val _state = MutableStateFlow<SessionState>(SessionState.Checking)
    val state = _state.asStateFlow()

    private val _events = Channel<SessionEvent>(capacity = Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    init {
        checkSession()
    }

    fun checkSession(){
        viewModelScope.launch {
            _state.value = SessionState.Checking
            repository.getCurrentUser()
                .onSuccess { user->
                    _state.value = SessionState.Authenticated(user)
                }
                .onError { error->
                    if (error == DataError.Remote.UNAUTHORIZE || error == DataError.Remote.FORBIDDEN){
                        _state.value = SessionState.UnAuthenticated
                    }
                    else{
                        _state.value = SessionState.AuthenticationFailed
                    }
                }
        }
    }

    fun logout(){
        viewModelScope.launch {
            repository.logout()
                .onSuccess {
                    _state.value = SessionState.UnAuthenticated
                }
                .onError {
                    _events.send(SessionEvent.ShowSnackBar("خروج از حساب کاربری انجام نشد"))
                }
        }
    }
}