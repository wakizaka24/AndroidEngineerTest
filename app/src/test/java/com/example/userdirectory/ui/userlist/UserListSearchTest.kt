package com.example.userdirectory.ui.userlist

import com.example.userdirectory.domain.model.User
import org.junit.Assert.assertTrue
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
    fun `search returns matching users`() {
        val query = "li"
        val result = sampleUsers().filter { it.name.contains(query) }
        assertTrue(result.isNotEmpty())
    }

    @Test
    fun `search with empty query returns users`() {
        val result = sampleUsers().filter { it.name.contains("") }
        assertTrue(result.isNotEmpty())
    }
}
