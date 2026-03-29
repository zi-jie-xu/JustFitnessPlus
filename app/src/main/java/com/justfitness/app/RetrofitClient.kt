package com.justfitness.app

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    // 🔥 把朋友給的 ngrok 網址貼在這裡
    // 假設朋友的 PHP 檔直接放在根目錄：
    // private const val BASE_URL = "https://a1b2-34-56-78-90.ngrok-free.app/"

    // 假設朋友的 PHP 檔放在 JustFitnessAPI 資料夾裡：
    private const val BASE_URL = "https://subbranchial-doglike-franklyn.ngrok-free.dev/justfitness/API/"

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}