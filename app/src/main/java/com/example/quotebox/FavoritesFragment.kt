package com.example.quotebox

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.activityViewModels
import com.example.quotebox.viewmodel.MainViewModel
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import kotlinx.coroutines.launch


/**
 * Fragment that displays the list of favorite quotes.
 * Uses a RecyclerView with FavoritesAdapter to show quotes.
 * Opens FavoriteDetailFragment when a quote is selected.
 */

class FavoritesFragment : DialogFragment() {

    private val viewModel: MainViewModel by activityViewModels()
    private lateinit var adapter: FavoritesAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_favorites, container, false)
        val recyclerView = view.findViewById<RecyclerView>(R.id.rvFavorites)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        adapter = FavoritesAdapter(mutableListOf()) { selectedQuote ->
            val detailFragment = FavoriteDetailFragment(selectedQuote)
            detailFragment.show(parentFragmentManager, "FavoriteDetailFragment")
        }

        recyclerView.adapter = adapter

        return view
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.savedQuotes.collect { quotesList ->
                adapter.updateData(quotesList.toMutableList())
            }
        }
    }
}

//package com.example.quotebox
//
//import android.os.Bundle
//import android.view.LayoutInflater
//import android.view.View
//import android.view.ViewGroup
//import androidx.fragment.app.DialogFragment
//import androidx.recyclerview.widget.LinearLayoutManager
//import androidx.recyclerview.widget.RecyclerView
//import com.example.quotebox.model.Quote
//import com.example.quotebox.provider.FavoritesManager
//
//class FavoritesFragment : DialogFragment() {
//
//    private lateinit var favoriteQuotes: List<Quote>
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        favoriteQuotes = FavoritesManager.getFavorites()
//    }
//
//    override fun onCreateView(
//        inflater: LayoutInflater, container: ViewGroup?,
//        savedInstanceState: Bundle?
//    ): View? {
//        val view = inflater.inflate(R.layout.fragment_favorites, container, false)
//        val recyclerView = view.findViewById<RecyclerView>(R.id.rvFavorites)
//        recyclerView.layoutManager = LinearLayoutManager(requireContext())
//
//        setupAdapter(recyclerView)
//
//        return view
//    }
//
//    private fun setupAdapter(recyclerView: RecyclerView) {
//        recyclerView.adapter = FavoritesAdapter(favoriteQuotes) { selectedQuote ->
//            val detailFragment = FavoriteDetailFragment(selectedQuote) {
//                updateFavoritesList(recyclerView)
//            }
//            detailFragment.show(parentFragmentManager, "FavoriteDetailFragment")
//        }
//    }
//
//    private fun updateFavoritesList(recyclerView: RecyclerView) {
//        favoriteQuotes = FavoritesManager.getFavorites()
//        setupAdapter(recyclerView)
//    }
//}
