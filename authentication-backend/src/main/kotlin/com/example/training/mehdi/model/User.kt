package com.example.training.mehdi.model

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import jakarta.persistence.Table

@Entity
@Table(name = "users")
class User(
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id : Long?= null,

    @Column(nullable = false , unique = true)
    val username : String,

    @Column(nullable = false)
    val hashPassword : String,

    @Column(nullable = true)
    val name : String?= null,

    @OneToMany(mappedBy = "user",fetch = FetchType.LAZY, orphanRemoval = true)
    val order : MutableList<Order> = mutableListOf()
)