package com.example.userdirectory.ui.userlist

import com.example.userdirectory.domain.model.User
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Tests for the user list search feature.
 */
class UserListSearchTest {

    private fun sampleUsers() = listOf(
        User(1, "Alice", "alice", "alice@example.com", "", "", "", ""),
        User(2, "Bob", "bob", "bob@example.com", "", "", "", ""),
        User(3, "Charlie", "charlie", "charlie@example.com", "", "", "", ""),
    )

    @Test
    fun `search and clear preserve the original list`() {
        val users = sampleUsers()
        assertEquals(listOf(1, 3), filterUsers(users, "li").map { it.id })
        assertEquals(listOf(2), filterUsers(users, "Bob").map { it.id })
        assertEquals(listOf(1, 2, 3), filterUsers(users, "").map { it.id })
        assertEquals(listOf(1, 2, 3), users.map { it.id })
    }

    @Test
    fun `case whitespace and no result`() {
        assertEquals(listOf(1), filterUsers(sampleUsers(), " ALICE ").map { it.id })
        assertEquals(emptyList<Int>(), filterUsers(sampleUsers(), "not found").map { it.id })
    }
}
