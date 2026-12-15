package com.example.training.mehdi.service

import com.example.training.mehdi.error.exceptions.ConflictException
import com.example.training.mehdi.model.User
import com.example.training.mehdi.networking.dto.CreateUserRequest
import com.example.training.mehdi.repository.UserRepository
import jakarta.transaction.Transactional
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepository: UserRepository,
    private val passwordEncoder : PasswordEncoder
) {
    @Transactional
    fun createUser(request : CreateUserRequest) : User{
        val user = userRepository.findByUsername(request.username)
        if (user != null){
            throw ConflictException(
                "کاربر در حال حاضر وجود دارد"
            )
        }
        val newUser = User(
            username = request.username,
            hashPassword = passwordEncoder.encode(request.password)!!,
            name = request.name,
        )
        return userRepository.save(newUser)
    }
}