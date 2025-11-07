package com.example.quotebox

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.quotebox.model.Quote


/**
 * Adapter for displaying a list of favorite quotes.
 * Uses QuoteViewBinder to bind quote data to item views.
 * Handles item click events.
 */

class FavoritesAdapter(
    private val quotes: MutableList<Quote>,
    private val onItemClick: (Quote) -> Unit
) : RecyclerView.Adapter<FavoritesAdapter.FavoritesViewHolder>() {

    class FavoritesViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val binder = QuoteViewBinder(itemView)
        fun bind(quote: Quote, onClick: (Quote) -> Unit) {
            binder.bind(quote)
            itemView.setOnClickListener { onClick(quote) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavoritesViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_favorite, parent, false)
        return FavoritesViewHolder(view)
    }

    override fun onBindViewHolder(holder: FavoritesViewHolder, position: Int) {
        holder.bind(quotes[position], onItemClick)
    }

    override fun getItemCount(): Int = quotes.size

    fun updateData(newQuotes: List<Quote>) {
        quotes.clear()
        quotes.addAll(newQuotes)
        notifyDataSetChanged()
    }
}

