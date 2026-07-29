package com.example.userdirectory.data.remote.dto

import org.junit.Assert.assertEquals
import org.junit.Test

class UserDtoMapperTest {

    @Test
    fun `toDomain maps nested address and company`() {
        val dto = UserDto(
            id = 1,
            name = "Leanne Graham",
            username = "Bret",
            email = "leanne@example.com",
            phone = "1-770-736-8031",
            website = "hildegard.org",
            address = AddressDto(city = "Gwenborough"),
            company = CompanyDto(name = "Romaguera-Crona"),
        )

        val user = dto.toDomain()

        assertEquals(1, user.id)
        assertEquals("Gwenborough", user.city)
        assertEquals("Romaguera-Crona", user.companyName)
    }

    @Test
    fun `toDomain tolerates missing nested objects`() {
        val dto = UserDto(
            id = 2,
            name = "Ervin Howell",
            username = "Antonette",
            email = "ervin@example.com",
        )

        val user = dto.toDomain()

        assertEquals("", user.city)
        assertEquals("", user.companyName)
    }
}
