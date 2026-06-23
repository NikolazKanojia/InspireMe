package com.project.inspireme

import android.content.Context
import androidx.lifecycle.ViewModelProvider


class ViewModelFactory(val context: Context): ViewModelProvider.Factory {
    override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
        return ViewModel(context) as T

    }
}