package com.example.userdirectory.ui.userlist

import com.example.userdirectory.domain.model.User

internal fun filterUsers(users: List<User>, query: String): List<User> =
    users.filter { it.name.contains(query.trim(), ignoreCase = true) }
