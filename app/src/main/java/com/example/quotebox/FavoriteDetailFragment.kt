package com.example.quotebox

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.activityViewModels
import com.example.quotebox.model.Quote
import com.example.quotebox.viewmodel.MainViewModel

class FavoriteDetailFragment(
    private val quote: Quote,
) : DialogFragment() {

    private val viewModel: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_favorite_detail, container, false)

        val tvQuote = view.findViewById<TextView>(R.id.tvQuote)
        val tvAuthor = view.findViewById<TextView>(R.id.tvAuthor)
        val btnKeep = view.findViewById<ImageView>(R.id.btnKeep)
        val btnDelete = view.findViewById<ImageView>(R.id.btnDelete)

        tvQuote.text = quote.quote
        tvAuthor.text = quote.author

        btnKeep.setOnClickListener {
            dismiss()
        }

        btnDelete.setOnClickListener {
            viewModel.deleteQuote(quote.id)

            Toast.makeText(
                requireContext(),
                getString(R.string.removed_from_favorites),
                Toast.LENGTH_SHORT
            ).show()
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
