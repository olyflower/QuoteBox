package com.example.quotebox.provider

import com.example.quotebox.api.RetrofitInstance
import com.example.quotebox.model.Quote

class QuoteProvider {

    suspend fun getRandomQuote(): List<Quote> {
        return RetrofitInstance.api.getRandomQuote()
    }

    suspend fun getQuoteByAuthor(author: String): List<Quote> {
        return try {
            RetrofitInstance.api.getQuoteByAuthor(author)
        } catch (_: Exception) {
            getRandomQuote()
        }
    }
}
