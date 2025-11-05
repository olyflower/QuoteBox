package com.example.quotebox

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.quotebox.model.Quote

class FavoritesAdapter(
    private val quotes: List<Quote>,
    private val onItemClick: (Quote) -> Unit
) : RecyclerView.Adapter<FavoritesAdapter.FavoritesViewHolder>() {

    class FavoritesViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvQuote: TextView = itemView.findViewById(R.id.tvQuote)
        val tvAuthor: TextView = itemView.findViewById(R.id.tvAuthor)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavoritesViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_favorite, parent, false)
        return FavoritesViewHolder(view)
    }

    override fun onBindViewHolder(holder: FavoritesViewHolder, position: Int) {
        val quote = quotes[position]
        holder.tvQuote.text = quote.quote
        holder.tvAuthor.text = quote.author

        holder.itemView.setOnClickListener {
            onItemClick(quote)
        }
    }

    override fun getItemCount(): Int = quotes.size
}

