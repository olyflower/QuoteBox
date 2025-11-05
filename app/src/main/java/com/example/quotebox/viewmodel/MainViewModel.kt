package com.example.quotebox.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.quotebox.R
import com.example.quotebox.api.RetrofitInstance
import com.example.quotebox.db.AppDatabase
import com.example.quotebox.db.QuoteRepository
import com.example.quotebox.model.Quote
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: QuoteRepository

    private val _currentQuote = MutableStateFlow<Quote?>(null)
    val currentQuote: StateFlow<Quote?> = _currentQuote

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error
    val savedQuotes: Flow<List<Quote>>

    init {
        val quoteDao = AppDatabase.getInstance(application).quoteDao()
        val apiService = RetrofitInstance.api
        repository = QuoteRepository(quoteDao, apiService)
        savedQuotes = repository.getAllSavedQuotes()
    }


    fun fetchRandomQuote() {
        viewModelScope.launch {
            try {
                val quotes = repository.getNewRandomQuote()
                _currentQuote.value = quotes.firstOrNull()
                _error.value = null
            } catch (e: Exception) {
                handleError(e)
            }
        }
    }

    fun fetchQuoteByAuthor(author: String) {
        viewModelScope.launch {
            try {
                val quotes = repository.getNewQuoteByAuthor(author)
                _currentQuote.value = quotes.firstOrNull()
                _error.value = null
            } catch (e: Exception) {
                handleError(e)
            }
        }
    }

    fun saveCurrentQuote() {
        _currentQuote.value?.let { quoteToSave ->
            viewModelScope.launch {
                try {
                    repository.saveQuote(quoteToSave)
                } catch (e: Exception) {
                    _error.value = "Error: ${e.message}"
                }
            }
        }
    }

    fun deleteQuote(quoteId: Int) {
        viewModelScope.launch {
            try {
                repository.deleteQuote(quoteId)
            } catch (e: Exception) {
                _error.value = "Error: ${e.message}"
            }
        }
    }

    private fun handleError(e: Exception) {
        val context = getApplication<Application>().applicationContext
        val message = context.getString(
            R.string.error_loading,
            e.message ?: context.getString(R.string.error)
        )
        _error.value = message
        _currentQuote.value = null
    }
}