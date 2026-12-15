package com.example.mehdi.presentation.auth.login.components

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mehdi.core.error.onError
import com.example.mehdi.core.error.onSuccess
import com.example.mehdi.core.utils.toUserFriendlyText
import com.example.mehdi.data.dto.LoginRequest
import com.example.mehdi.domain.repository.MainRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(
    private val repository: MainRepository,
): ViewModel(){

    private val _state = MutableStateFlow(LoginState())
    val state = _state.asStateFlow()

    private val _events = Channel<LoginEvents>()
    val events = _events.receiveAsFlow()

    fun showSnackBar(message: String){
        viewModelScope.launch {
            _events.send(LoginEvents.ShowSnackBar(message))
        }
    }

    fun onAction(action: LoginActions){
         when(action) {
             is LoginActions.OnUsernameChange->{
                 _state.update { it.copy(username = action.value) }
             }
             is LoginActions.OnPasswordChange->{
                 _state.update { it.copy(password = action.value) }
             }
             is LoginActions.OnSubmitClick->{
                 loginSubmit()
             }

             else -> {}
         }
    }

    private fun loginSubmit() {
        val values = _state.value
        val password = _state.value.password
        if( values.username.isBlank() || password.isBlank()){
            showSnackBar("لظفا همه‌ی مقادیر را بنویسید")
            return
        }
        if (password.length < 6){
            showSnackBar("طول رمز عبور نباید کمتر از ۶ باشد")
            return
        }
        if (!(password.any { it.isUpperCase() })){
            showSnackBar("رمز عبور باید حداق شامل یک حرف بزرگ باشد")
            return
        }
        if (!(Regex("[^a-zA-Z0-9]").containsMatchIn(password))){
            showSnackBar("رمز عبور باید حداقل شامل یک کاراکتر ($,&,*) باشد")
            return
        }
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            repository.login(LoginRequest(
                username = values.username,
                password = values.password
            ))
                .onSuccess { authResponse ->
                    _state.update { it.copy(isLoading = false, username = "", password = "") }
                    _events.send(LoginEvents.OnLoginSuccess)
                    showSnackBar(" ورود با‌موفقیت انجام شد: ${authResponse.message}")
                }
                .onError { error->
                    _state.update { it.copy(isLoading = false, username = "", password = "") }
                    showSnackBar(" خطا هنگام ورود: ${error.toUserFriendlyText()}")
                }
        }
    }
}