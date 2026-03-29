package com.justfitness.app

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    // 這是原本的登入通道
    @POST("login.php")
    fun testLogin(@Body request: LoginRequest): Call<LoginResponse>

    // 🟢 這是新增的註冊通道 (消除紅字的救命解藥 2)
    @POST("register.php")
    fun register(@Body request: RegisterRequest): Call<RegisterResponse>
}