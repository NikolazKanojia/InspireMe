package com.project.inspireme

import android.content.Context
import androidx.lifecycle.ViewModel
import com.google.gson.Gson

class ViewModel(val context: Context) : ViewModel() {

    private var quoteList: Array<Quote> = emptyArray()
    private var currentIndex: Int = 0

    init {
        quoteList= LoadQutoesromAssets()
    }

    private fun LoadQutoesromAssets(): Array<Quote> {

        val inputStream= context.assets.open("Quotes.json")
        val Size= inputStream.available()
        val buffer= ByteArray(Size)
        inputStream.read(buffer)
        inputStream.close()
        val json= String(buffer, Charsets.UTF_8)
        val gson= Gson()
        return gson.fromJson(json, Array<Quote>::class.java)
    }

    fun getCurrentQuote(): Quote {
        return quoteList[currentIndex]
    }

    fun getNextQuote():Quote {
        currentIndex++
        if (currentIndex >= quoteList.size) {
            currentIndex = 0
        }
        return quoteList[currentIndex]
    }
    fun getPreviousQuote():Quote {
        if (currentIndex > 0) {
            currentIndex--
        }
        return quoteList[currentIndex]
    }


}