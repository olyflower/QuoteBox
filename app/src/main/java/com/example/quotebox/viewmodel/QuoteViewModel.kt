package com.example.quotebox.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quotebox.model.Quote
import com.example.quotebox.provider.QuoteProvider
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class QuoteViewModel : ViewModel() {

    private val provider = QuoteProvider()

    private val _quote = MutableStateFlow<Quote?>(null)
    val quote: StateFlow<Quote?> = _quote

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun fetchRandomQuote() {
        viewModelScope.launch {
            try {
                val quotes = provider.getRandomQuote()
                _quote.value = quotes.firstOrNull()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

    fun fetchQuoteByAuthor(authorTag: String?) {
        viewModelScope.launch {
            try {
                val quotes = if (!authorTag.isNullOrEmpty() && authorTag != "random") {
                    provider.getQuoteByAuthor(authorTag)
                } else {
                    provider.getRandomQuote()
                }
                _quote.value = quotes.firstOrNull()
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }

}
