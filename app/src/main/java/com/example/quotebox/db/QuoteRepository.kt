package com.example.quotebox.db

import com.example.quotebox.model.Quote
import com.example.quotebox.api.ApiService
import kotlinx.coroutines.flow.Flow

class QuoteRepository(
    private val quoteDao: QuoteDao,
    private val apiService: ApiService
) {

    fun getAllSavedQuotes(): Flow<List<Quote>> {
        return quoteDao.getAllSavedQuotes()
    }

    suspend fun saveQuote(quote: Quote) {
        quoteDao.insertQuote(quote)
    }

    suspend fun deleteQuote(quoteId: Int) {
        quoteDao.deleteQuoteById(quoteId)
    }

    suspend fun getNewRandomQuote(): List<Quote> {
        return apiService.getRandomQuote()
    }

    suspend fun getNewQuoteByAuthor(author: String): List<Quote> {
        return apiService.getQuoteByAuthor(author)
    }
}