package com.example.quotebox

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import com.example.quotebox.viewmodel.MainViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

/**
 * NavbarFragment — fragment responsible for the bottom navigation bar.
 * Handles:
 * - navigating to the main screen (MainActivity) when the Home icon is clicked;
 * - opening the FavoritesFragment when the Favorites icon is clicked,
 */

class NavbarFragment : Fragment() {

    private val viewModel: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_navbar, container, false)

        val homeIcon = view.findViewById<ImageView>(R.id.ivHome)
        val favoritesIcon = view.findViewById<ImageView>(R.id.ivFavorites)

        homeIcon.setOnClickListener {

            if (activity !is MainActivity) {
                val intent = Intent(requireContext(), MainActivity::class.java)

                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
                startActivity(intent)
                requireActivity().finish()
            }
        }

        favoritesIcon.setOnClickListener {
            viewLifecycleOwner.lifecycleScope.launch {
                val favorites = viewModel.savedQuotes.first()

                if (favorites.isEmpty()) {
                    Toast.makeText(requireContext(), getString(R.string.no_favorites), Toast.LENGTH_SHORT).show()
                } else {
                    val favoritesFragment = FavoritesFragment()
                    favoritesFragment.show(parentFragmentManager, "FavoritesFragment")
                }
            }
        }

        return view
    }
}


//package com.example.quotebox
//
//import android.content.Intent
//import android.os.Bundle
//import android.view.LayoutInflater
//import android.view.View
//import android.view.ViewGroup
//import android.widget.ImageView
//import android.widget.Toast
//import androidx.fragment.app.Fragment
//import com.example.quotebox.provider.FavoritesManager
//
//class NavbarFragment : Fragment() {
//
//    override fun onCreateView(
//        inflater: LayoutInflater, container: ViewGroup?,
//        savedInstanceState: Bundle?
//    ): View? {
//        val view = inflater.inflate(R.layout.fragment_navbar, container, false)
//
//        val homeIcon = view.findViewById<ImageView>(R.id.ivHome)
//        val favoritesIcon = view.findViewById<ImageView>(R.id.ivFavorites)
//
//        homeIcon.setOnClickListener {
//
//            if (activity !is MainActivity) {
//                val intent = Intent(requireContext(), MainActivity::class.java)
//
//                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP)
//                startActivity(intent)
//                requireActivity().finish()
//            }
//        }
//
//        favoritesIcon.setOnClickListener {
//            val favorites = FavoritesManager.getFavorites()
//            if (favorites.isEmpty()) {
//                Toast.makeText(requireContext(), getString(R.string.no_favorites), Toast.LENGTH_SHORT).show()
//            } else {
//                val favoritesFragment = FavoritesFragment()
//                favoritesFragment.show(parentFragmentManager, "FavoritesFragment")
//            }
//        }
//
//        return view
//    }
//}
