package com.example.quotebox

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.quotebox.databinding.ActivityOptionsBinding


/**
 * OptionsActivity — activity responsible for selecting a preferred author.
 * Handles:
 * - saving the selected author and returning it to MainActivity;
 * - defaulting to a random author if no selection is made;
 * - showing a Toast message to confirm the selection or notify that no option was chosen.
 */
class OptionsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityOptionsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityOptionsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSaveOptions.setOnClickListener {
            val selectedAuthor = when {
                binding.rbEinstein.isChecked -> "Albert Einstein"
                binding.rbConfucius.isChecked -> "Confucius"
                binding.rbMayaAngelou.isChecked -> "Maya Angelou"
                binding.rbOscarWilde.isChecked -> "Oscar Wilde"
                binding.rbMarkTwain.isChecked -> "Mark Twain"
                binding.rbMarcusAurelius.isChecked -> "Marcus Aurelius"
                binding.rbSteveJobs.isChecked -> "Steve Jobs"
                else -> null
            }

            val authorToSend = selectedAuthor ?: "random"

            val intent = Intent().apply {
                putExtra("author", authorToSend)
            }

            val message = if (selectedAuthor == null) {
                getString(R.string.button_no_options)
            } else {
                getString(R.string.author_saved, selectedAuthor)
            }

            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()

            setResult(RESULT_OK, intent)
            finish()
        }
    }
}
