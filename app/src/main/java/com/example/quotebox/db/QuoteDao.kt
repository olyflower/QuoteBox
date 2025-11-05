package com.example.quotebox.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.quotebox.model.Quote
import kotlinx.coroutines.flow.Flow

@Dao
interface QuoteDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuote(quote: Quote)

    @Query("SELECT * FROM quotes_table ORDER BY author ASC")
    fun getAllSavedQuotes(): Flow<List<Quote>>

    @Query("DELETE FROM quotes_table WHERE id = :quoteId")
    suspend fun deleteQuoteById(quoteId: Int)

    @Query("SELECT * FROM quotes_table WHERE id = :quoteId")
    suspend fun getQuoteById(quoteId: Int): Quote?
}