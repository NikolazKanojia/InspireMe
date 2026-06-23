package com.project.inspireme

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.project.inspireme.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    lateinit var viewModel: ViewModel
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding=ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        viewModel= ViewModelProvider(this, ViewModelFactory(applicationContext)).get(ViewModel::class.java)

        setText(viewModel.getCurrentQuote())
        onClickListiner()
    }

    private fun onClickListiner() {
        binding.btnNext.setOnClickListener {
            setText(viewModel.getNextQuote())
        }
        binding.btnPrevious.setOnClickListener {
            setText(viewModel.getPreviousQuote())
        }
        binding.sharebtn.setOnClickListener {

            val intent= Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT,viewModel.getCurrentQuote().quote)
            startActivity(
                Intent.createChooser(intent, "Share Quote")
            )
        }
    }

    private fun setText(quote: Quote) {
        binding.tvQuote.text = quote.quote
        binding.tvAuthor.text = quote.author
        Log.d("tvQuote","${quote.quote}")
        Log.d("tvAuthor","${quote.author}")
    }

}