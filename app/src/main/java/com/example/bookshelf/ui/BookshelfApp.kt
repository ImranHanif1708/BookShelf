package com.example.bookshelf.ui

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import com.example.bookshelf.R
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.bookshelf.data.BookList
import com.example.bookshelf.data.fake.Bookshelf
import com.example.bookshelf.data.fake.Item
import com.example.bookshelf.ui.theme.BookShelfTheme

@Composable
fun BookShelfApp(modifier: Modifier, booksUiState: BooksUiState, viewModel: BooksViewModel) {

    when(booksUiState){
        is BooksUiState.Success -> BooksList(
            books = booksUiState.books,
            viewModel = viewModel,
            modifier = modifier
        )
        is BooksUiState.Loading -> LoadingScreen(
            modifier = modifier
        )
        is BooksUiState.Error -> ErrorScreen(
            modifier = modifier,
            onRetry = { /* Retry logic */ }
        )
    }

}

@Composable
fun BooksList(books: Bookshelf, viewModel: BooksViewModel, modifier: Modifier) {

    var defaultQuery by remember { mutableStateOf("") }
    val focusManager = LocalFocusManager.current

    Column(
        modifier = modifier
            .fillMaxWidth()
           // .padding(8.dp, 8.dp, 8.dp, 0.dp)
            .pointerInput(Unit) {
                detectTapGestures(
                    onTap = {
                        focusManager.clearFocus()
                    }
                )
            },
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextField(
            value = defaultQuery,
            onValueChange = { defaultQuery = it ; viewModel.defaultQuery = defaultQuery },
            label = { Text("Search Books") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Go
            ),
            keyboardActions = KeyboardActions(
                onGo = {
                    viewModel.loadBooks()
                    focusManager.clearFocus()
                }
            ),
            trailingIcon = {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search Icon",
                    modifier = Modifier
                        .padding(8.dp)
                        .clickable( onClick = viewModel::loadBooks)
                )
            },
            singleLine = true,
            maxLines = 1
        )

        LazyVerticalGrid(
            modifier = Modifier
                .fillMaxHeight()
                .padding(8.dp),
            columns = GridCells.Adaptive(minSize = 160.dp),
        ) {

            items(books.items) { book ->
                BookCard(
                    book = book,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(4.dp)
                        .clickable {
                            // Handle book click, e.g., navigate to details
                            Log.d("BooksList", "Book clicked: ${book.volumeInfo.title}")
                        }
                )
            }
        }
    }
}

@Composable
fun BookCard(book: Item, modifier: Modifier) {
                Card(
                    modifier = modifier.padding(4.dp)
                        .aspectRatio(2f/3f),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ){

    Log.d("BooksList", "Book: ${book.volumeInfo.title}, Thumbnail: ${book.volumeInfo.imageLinks.thumbnail}")
    AsyncImage(
        model = ImageRequest.Builder(context = LocalContext.current)
            .data(book.volumeInfo.imageLinks.thumbnail)
            .crossfade(true)
            .build(),
        error = painterResource(id = R.drawable.ic_launcher_background),
        placeholder = painterResource(id = R.drawable.ic_launcher_foreground),
        onError = { error -> Log.e("AsyncImage", "Image load error: $error") },
        contentDescription = book.volumeInfo.title,

        modifier = Modifier
            .fillMaxSize()
            .aspectRatio(2f/3f),
        contentScale = ContentScale.FillHeight,

    )
    //                Text(
    //                    text = book.volumeInfo.title,
    //                    modifier = Modifier.padding(8.dp)
    //                )
     }
}

@Composable
fun LoadingScreen(modifier: Modifier) {
    // Implementation of the loading screen UI goes here
    // For example, you could show a progress indicator
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "Loading...",
            modifier = modifier
        )
    }
}

@Composable
fun ErrorScreen(modifier: Modifier, onRetry: () -> Unit) {
    // Implementation of the error screen UI goes here
    // For example, you could show an error message and a retry button
    Column (
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            text = "Error loading books. Please try again.",
            modifier = modifier
        )
        // You can add a button to retry loading books
        // Button(onClick = onRetry) {
        //     Text(text = "Retry")
        // }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BookShelfTheme {
        Greeting("Android")
    }
}