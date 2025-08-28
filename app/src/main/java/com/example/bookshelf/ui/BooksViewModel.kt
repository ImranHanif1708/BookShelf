package com.example.bookshelf.ui

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bookshelf.data.fake.Bookshelf
import com.example.bookshelf.network.BooksRepository
import com.example.bookshelf.network.RetrofitHelper
import kotlinx.coroutines.launch

sealed interface BooksUiState {
    data class Success(val books: Bookshelf) : BooksUiState
    object Loading : BooksUiState
    object Error : BooksUiState
}

class BooksViewModel : ViewModel() {
    private val apiService = RetrofitHelper.retrofitService
    private val repository = BooksRepository(apiService)

    var defaultQuery by mutableStateOf("playstation")


    var currentState : BooksUiState by mutableStateOf(BooksUiState.Loading)
        private set

    init {
        loadBooks()
    }

    fun loadBooks(){
        viewModelScope.launch{
            try {
                val bookList = repository.getBooks(defaultQuery)
                if (bookList.isSuccessful && bookList.body() != null) {
                    currentState = BooksUiState.Success(bookList.body()!!)
                    Log.d("QuoteViewModel", "Books fetched successfully: ${bookList.body()}")
                } else {
                    Log.e("QuoteViewModel", "Response failed: ${bookList.code()} - ${bookList.errorBody()?.string()}")
                    currentState = BooksUiState.Error
                }
            } catch (e: Exception) {
                Log.e("QuoteViewModel", "Error fetching quote: ${e.message}", e)
                currentState = BooksUiState.Error
            }
        }

    }
}