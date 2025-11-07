package com.example.quotebox

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import com.example.quotebox.databinding.ActivityMainBinding
import com.example.quotebox.provider.AppPreferences
import com.example.quotebox.viewmodel.MainViewModel


/**
 * MainActivity — the main activity of the QuoteBox application.
 * Responsible for:
 * - displaying a random or selected quote based on user input or selected author;
 * - showing a loading indicator while fetching quotes;
 * - saving quotes to the favorites list;
 * - navigating to the settings screen (OptionsActivity).
 */


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    private val settingsLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == RESULT_OK) {
                val data = result.data
                val selectedAuthor = data?.getStringExtra("author")

                if (selectedAuthor.isNullOrEmpty() || selectedAuthor == "random") {
                    viewModel.fetchRandomQuote()
                } else {
                    selectedAuthor.let {
                        viewModel.fetchQuoteByAuthor(it)
                    }
                }
            }
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        AppPreferences.init(this)
        val savedName = AppPreferences.getUserName()
        if (!savedName.isNullOrEmpty()) {
            binding.etUserName.setText(savedName)
        }

        binding.tvQuote.visibility = View.GONE
        binding.tvAuthor.visibility = View.GONE
        binding.btnFavorite.visibility = View.GONE
        binding.btnFavorite.visibility = View.GONE

        lifecycleScope.launch {
            kotlinx.coroutines.flow.combine(
                viewModel.isLoading,
                viewModel.currentQuote,
                viewModel.error
            ) { isLoading, quote, error ->
                Triple(isLoading, quote, error)
            }.collect { (isLoading, quote, error) ->
                binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE

                when {
                    error != null -> {
                        Toast.makeText(this@MainActivity, error, Toast.LENGTH_LONG).show()
                        binding.tvQuote.visibility = View.GONE
                        binding.tvAuthor.visibility = View.GONE
                        binding.btnFavorite.visibility = View.GONE
                    }

                    !isLoading && quote != null -> {
                        binding.tvQuote.text = quote.quote
                        binding.tvAuthor.text = quote.author
                        binding.tvQuote.visibility = View.VISIBLE
                        binding.tvAuthor.visibility = View.VISIBLE
                        binding.btnFavorite.visibility = View.VISIBLE
                    }

                    else -> {
                        binding.tvQuote.visibility = View.GONE
                        binding.tvAuthor.visibility = View.GONE
                        binding.btnFavorite.visibility = View.GONE
                    }
                }
            }
        }

        binding.btnFavorite.setOnClickListener {
            viewModel.saveCurrentQuote()

            Toast.makeText(
                this,
                getString(R.string.added_to_favorites),
                Toast.LENGTH_SHORT
            ).show()

            binding.btnFavorite.setImageResource(R.drawable.outline_bookmark_heart_24)
        }

        binding.btnGetQuote.setOnClickListener {
            val enteredText = binding.etUserName.text.toString()

            val displayName = when {
                enteredText.isEmpty() -> "User"
                !enteredText.matches(Regex("^[a-zA-Z]+$")) -> {
                    Toast.makeText(
                        this,
                        "Name must contain only English letters",
                        Toast.LENGTH_SHORT
                    ).show()
                    return@setOnClickListener
                }

                else -> enteredText
            }

            AppPreferences.saveUserName(enteredText)

            binding.tvGreeting.visibility = View.GONE

            viewModel.fetchRandomQuote()

            binding.tvGreeting.text = getString(R.string.toast_quote, displayName)
            binding.tvGreeting.visibility = View.VISIBLE
        }

        binding.btnOptions.setOnClickListener {
            val intent = Intent(this, OptionsActivity::class.java)
            settingsLauncher.launch(intent)
        }
    }

}

//package com.example.quotebox
//
//import android.content.Intent
//import android.os.Bundle
//import android.view.View
//import android.widget.Toast
//import androidx.activity.result.contract.ActivityResultContracts
//import androidx.appcompat.app.AppCompatActivity
//import androidx.lifecycle.asLiveData
//import com.example.quotebox.databinding.ActivityMainBinding
//import com.example.quotebox.model.Quote
//import com.example.quotebox.provider.FavoritesManager
//import com.example.quotebox.viewmodel.QuoteViewModel
//
//class MainActivity : AppCompatActivity() {
//
//    private lateinit var binding: ActivityMainBinding
//    private val viewModel: QuoteViewModel by lazy { QuoteViewModel() }
//
//    private val settingsLauncher =
//        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
//            if (result.resultCode == RESULT_OK) {
//                val data = result.data
//                val selectedAuthor = data?.getStringExtra("author")
//
//                if (selectedAuthor.isNullOrEmpty() || selectedAuthor == "random") {
//                    viewModel.fetchRandomQuote()
//                } else {
//                    viewModel.fetchQuoteByAuthor(selectedAuthor)
//                }
//            }
//        }
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        binding = ActivityMainBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//        FavoritesManager.init(this)
//
//        binding.tvQuote.visibility = View.GONE
//        binding.tvAuthor.visibility = View.GONE
//        binding.btnFavorite.visibility = View.GONE
//
//        viewModel.quote.asLiveData().observe(this) { quote ->
//            quote?.let {
//                binding.tvQuote.text = it.quote
//                binding.tvAuthor.text = it.author
//                binding.tvQuote.visibility = View.VISIBLE
//                binding.tvAuthor.visibility = View.VISIBLE
//                binding.btnFavorite.visibility = View.VISIBLE
//            }
//        }
//
//        binding.btnFavorite.setOnClickListener {
//            val quoteText = binding.tvQuote.text.toString()
//            val authorText = binding.tvAuthor.text.toString()
//
//            if (quoteText.isNotEmpty()) {
//                val quote = Quote(quote = quoteText, author = authorText)
//                FavoritesManager.addFavorite(quote)
//
//                Toast.makeText(
//                    this,
//                    getString(R.string.added_to_favorites),
//                    Toast.LENGTH_SHORT
//                ).show()
//
//                binding.btnFavorite.setImageResource(R.drawable.outline_bookmark_heart_24)
//            }
//        }
//
//        viewModel.error.asLiveData().observe(this) { errorMsg ->
//            errorMsg?.let {
//                Toast.makeText(
//                    this,
//                    "${getString(R.string.error)}: $it",
//                    Toast.LENGTH_SHORT
//                ).show()
//            }
//        }
//
//        binding.btnGetQuote.setOnClickListener {
//            val displayName = binding.etUserName.text.toString().ifEmpty { "User" }
//
//            binding.tvQuote.visibility = View.GONE
//            binding.tvAuthor.visibility = View.GONE
//            binding.tvGreeting.visibility = View.GONE
//
//            viewModel.fetchRandomQuote()
//
//            binding.tvGreeting.text = getString(R.string.toast_quote, displayName)
//            binding.tvGreeting.visibility = View.VISIBLE
//        }
//
//        binding.btnOptions.setOnClickListener {
//            val intent = Intent(this, OptionsActivity::class.java)
//            settingsLauncher.launch(intent)
//        }
//    }
//
//}

