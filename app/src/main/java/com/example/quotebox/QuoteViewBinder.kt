package com.example.quotebox

import android.view.View
import android.widget.TextView
import com.example.quotebox.model.Quote


/**
 * QuoteViewBinder — helper class for binding a Quote object to a view.
 * Responsible for:
 * - displaying the quote text in a TextView;
 * - displaying the author in a TextView.
 */

class QuoteViewBinder(rootView: View) {

    private val tvQuote: TextView = rootView.findViewById(R.id.tvQuote)
    private val tvAuthor: TextView = rootView.findViewById(R.id.tvAuthor)

    fun bind(quote: Quote) {
        tvQuote.text = quote.quote
        tvAuthor.text = quote.author
    }
}
