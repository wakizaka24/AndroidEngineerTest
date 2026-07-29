package com.example.userdirectory.data.remote.dto

import com.example.userdirectory.domain.model.User
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val id: Int,
    val name: String,
    val username: String,
    val email: String,
    val phone: String = "",
    val website: String = "",
    val address: AddressDto? = null,
    val company: CompanyDto? = null,
)

@Serializable
data class AddressDto(
    val city: String = "",
)

@Serializable
data class CompanyDto(
    val name: String = "",
)

fun UserDto.toDomain(): User = User(
    id = id,
    name = name,
    username = username,
    email = email,
    phone = phone,
    website = website,
    companyName = company?.name.orEmpty(),
    city = address?.city.orEmpty(),
)
