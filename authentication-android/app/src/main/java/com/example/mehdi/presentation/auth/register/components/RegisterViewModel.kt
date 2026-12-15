package com.example.mehdi.presentation.auth.register.components

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mehdi.core.error.onError
import com.example.mehdi.core.error.onSuccess
import com.example.mehdi.core.utils.toUserFriendlyText
import com.example.mehdi.data.dto.CreateUserRequest
import com.example.mehdi.domain.repository.MainRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class RegisterViewModel(
    private val repository: MainRepository
): ViewModel() {

    private val _state = MutableStateFlow(RegisterState())
    val state = _state.asStateFlow()

    private val _events = Channel<RegisterEvents>(capacity = Channel.BUFFERED)
    val events = _events.receiveAsFlow()

    fun onAction(action: RegisterActions){
        when(action) {
            is RegisterActions.OnNameChange -> {
                _state.update { it.copy(name = action.value) }
            }
            is RegisterActions.OnUsernameChange ->{
                _state.update { it.copy(username = action.value) }
            }

            is RegisterActions.OnPasswordChange -> {
                _state.update { it.copy(password = action.value) }
            }
            is RegisterActions.OnSubmitClick -> submitRegister()

            else -> {}
        }
    }

    private fun showSnackBar(message: String){
        viewModelScope.launch {
            _events.send(RegisterEvents.ShowSnackBar(message))
        }
    }

    fun submitRegister(){
        val values = _state.value
        val password = _state.value.password
        if(values.name.isBlank() || values.username.isBlank() || password.isBlank()){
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
        if (values.name.length < 3  || values.password.length < 3){
            showSnackBar("نام و رمز عبور نباید کمتر از ۳ کاراکتر باشند")
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            repository.register(CreateUserRequest(
                username = values.username,
                password = values.password,
                name = values.name
            )
            )
                .onSuccess { authResponse ->
                    _state.update { it.copy(
                        isLoading = false,
                        name = "",
                        password = "",
                        username = "",
                        )
                    }
                    _events.send(RegisterEvents.OnRegisterSuccess)
                    showSnackBar(" ثبت نام با‌موفقیت انجام شد ${authResponse.message}")
                }
                .onError { error ->
                    _state.update { it.copy(
                        isLoading = false
                    )
                    }
                    showSnackBar(" خطا هنگام ثبت‌نام ${error.toUserFriendlyText()}")
                }
        }
    }
}