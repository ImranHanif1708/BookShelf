package com.example.bookshelf.network

class BooksRepository(private val apiService: ApiService) {
    suspend fun getBooks(query: String) = apiService.getBooks(query = query)
}