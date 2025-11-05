package com.example.quotebox.api

import com.example.quotebox.model.Quote
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("randomquotes")
    suspend fun getRandomQuote(): List<Quote>

    @GET("quotes")
    suspend fun getQuoteByAuthor(
        @Query("author") author: String
    ): List<Quote>

}
