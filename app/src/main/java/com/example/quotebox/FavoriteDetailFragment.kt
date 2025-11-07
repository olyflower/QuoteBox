package com.example.quotebox

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.activityViewModels
import com.example.quotebox.model.Quote
import com.example.quotebox.viewmodel.MainViewModel


/**
 * FavoriteDetailFragment — a DialogFragment that displays detailed information
 * about a selected favorite quote.
 *
 * Responsibilities:
 * - Shows the quote text and author using QuoteViewBinder.
 * - Provides options to keep the quote (close the dialog) or delete it from favorites.
 * - Interacts with MainViewModel to perform deletion of quotes.
 */

class FavoriteDetailFragment(
    private val quote: Quote,
) : DialogFragment() {

    private val viewModel: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_favorite_detail, container, false)

        val btnKeep = view.findViewById<ImageView>(R.id.btnKeep)
        val btnDelete = view.findViewById<ImageView>(R.id.btnDelete)

        val binder = QuoteViewBinder(view)
        binder.bind(quote)

        btnKeep.setOnClickListener {
            dismiss()
        }

        btnDelete.setOnClickListener {
            viewModel.deleteQuote(quote.id)

            context?.let {
                Toast.makeText(
                    it,
                    getString(R.string.removed_from_favorites),
                    Toast.LENGTH_SHORT
                ).show()
            }

            dismiss()
        }

        return view
    }
}

//package com.example.quotebox
//
//import android.os.Bundle
//import android.view.LayoutInflater
//import android.view.View
//import android.view.ViewGroup
//import android.widget.ImageView
//import android.widget.TextView
//import android.widget.Toast
//import androidx.fragment.app.DialogFragment
//import com.example.quotebox.model.Quote
//import com.example.quotebox.provider.FavoritesManager
//
//class FavoriteDetailFragment(
//    private val quote: Quote,
//    private val onUpdated: () -> Unit
//) : DialogFragment() {
//
//    override fun onCreateView(
//        inflater: LayoutInflater, container: ViewGroup?,
//        savedInstanceState: Bundle?
//    ): View? {
//        val view = inflater.inflate(R.layout.fragment_favorite_detail, container, false)
//
//        val tvQuote = view.findViewById<TextView>(R.id.tvQuote)
//        val tvAuthor = view.findViewById<TextView>(R.id.tvAuthor)
//        val btnKeep = view.findViewById<ImageView>(R.id.btnKeep)
//        val btnDelete = view.findViewById<ImageView>(R.id.btnDelete)
//
//        tvQuote.text = quote.quote
//        tvAuthor.text = quote.author
//
//        btnKeep.setOnClickListener {
//            dismiss()
//        }
//
//        btnDelete.setOnClickListener {
//            FavoritesManager.removeFavorite(quote)
//            Toast.makeText(
//                requireContext(),
//                getString(R.string.removed_from_favorites),
//                Toast.LENGTH_SHORT
//            ).show()
//            onUpdated()
//            dismiss()
//        }
//
//        return view
//    }
//}
