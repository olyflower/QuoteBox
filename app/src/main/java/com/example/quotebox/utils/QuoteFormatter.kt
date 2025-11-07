package com.example.quotebox.utils

import com.example.quotebox.model.Quote

/**
 * TDD Task (Task 2): Implementation code.
 */
object QuoteFormatter {

    fun format(quote: Quote): String {
        return "${quote.quote} - ${quote.author}"
    }
}