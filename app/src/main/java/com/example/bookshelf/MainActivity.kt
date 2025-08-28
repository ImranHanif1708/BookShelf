package com.example.bookshelf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.bookshelf.ui.BookShelfApp
import com.example.bookshelf.ui.BooksViewModel
import com.example.bookshelf.ui.theme.BookShelfTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            BookShelfTheme {
                val viewModel : BooksViewModel = viewModel()
                Scaffold(modifier = Modifier.fillMaxSize()) { it
                    BookShelfApp(
                        modifier = Modifier.padding(it)
                        , booksUiState = viewModel.currentState,
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}

