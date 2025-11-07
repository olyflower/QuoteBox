package com.example.quotebox

import com.example.quotebox.utils.ValidationUtils
import org.junit.Test
import org.junit.Assert.*

/**
 * Unit test for ValidationUtils.
 */
class ValidationUtilsTest {

    @Test
    fun isValidName_EmptyString_ReturnsTrue() {
        // Expect 'true' because an empty string is valid (will become "User")
        val result = ValidationUtils.isValidName("")
        assertTrue("Empty string should be valid", result)
    }

    @Test
    fun isValidName_CorrectName_ReturnsTrue() {
        // Expect 'true' for a correct name
        val result = ValidationUtils.isValidName("Olha")
        assertTrue("Correct name 'Olha' should be valid", result)
    }

    @Test
    fun isValidName_NameWithNumbers_ReturnsFalse() {
        // Expect 'false' because the name contains numbers
        val result = ValidationUtils.isValidName("Olha123")
        assertFalse("Name with numbers 'Olha123' should be invalid", result)
    }

    @Test
    fun isValidName_NameWithSymbols_ReturnsFalse() {
        // Expect 'false' because the name contains symbols
        val result = ValidationUtils.isValidName("Olha!")
        assertFalse("Name with symbols 'Olha!' should be invalid", result)
    }

    @Test
    fun isValidName_NameWithSpaces_ReturnsFalse() {
        // Expect 'false' because the name contains a space
        val result = ValidationUtils.isValidName("Olha Yatsenko")
        assertFalse("Name with spaces 'Olha Yatsenko' should be invalid", result)
    }

    @Test
    fun isValidName_NonLatinChars_ReturnsFalse() {
        // Expect 'false' because the name contains non-Latin characters
        val result = ValidationUtils.isValidName("Ольга")
        assertFalse("Cyrillic name 'Ольга' should be invalid", result)
    }
}