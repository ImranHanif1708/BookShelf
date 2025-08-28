package com.example.bookshelf.network

import com.example.bookshelf.data.BookList
import com.example.bookshelf.data.fake.Bookshelf
import okhttp3.OkHttpClient
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

import retrofit2.http.GET
import retrofit2.http.Query
import java.util.concurrent.TimeUnit

private const val BASE_URL = "https://www.googleapis.com/"
interface ApiService {
    @GET("books/v1/volumes")
    suspend fun getBooks(@Query("q") query: String): Response<Bookshelf>
}

private val okHttpClient = OkHttpClient.Builder()
    .connectTimeout(30, TimeUnit.SECONDS)
    .readTimeout(30, TimeUnit.SECONDS)
    .writeTimeout(30, TimeUnit.SECONDS)
    .build()
private val retrofit = Retrofit.Builder()
    .baseUrl(BASE_URL)
    .client(okHttpClient)
    .addConverterFactory(GsonConverterFactory.create())
    .build()

    object RetrofitHelper {
        val retrofitService : ApiService by lazy {
            retrofit.create(ApiService::class.java)
        }
    }
