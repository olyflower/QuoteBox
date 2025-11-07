package com.example.quotebox

import com.example.quotebox.model.Quote
import com.example.quotebox.utils.QuoteFormatter
import org.junit.Test
import org.junit.Assert.*

/**
 * TDD Task
 */
class QuoteFormatterTest {

    @Test
    fun formatQuote_ReturnsCorrectString() {
        val quote = Quote(id = 1, quote = "To be or not to be", author = "Shakespeare")
        val formattedString = QuoteFormatter.format(quote)

        assertEquals("To be or not to be - Shakespeare", formattedString)
    }
}