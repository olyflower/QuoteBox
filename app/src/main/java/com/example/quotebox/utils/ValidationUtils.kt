package com.example.quotebox.utils

/**
 * Object-utility for checking (validation) of data.
 */
object ValidationUtils {

    /**
     * Checks whether the username is valid.
     * The name is considered valid if it is empty (it will become "User")
     * or consists only of English letters.
     */
    fun isValidName(name: String): Boolean {
        if (name.isEmpty()) {
            return true
        }

        return name.matches(Regex("^[a-zA-Z]+$"))
    }
}