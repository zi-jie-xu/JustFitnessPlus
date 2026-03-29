package com.justfitness.app

// ==========================================
// 🔴 登入用的包裹格式
// ==========================================
data class LoginRequest(
    val userId: String,
    val password: String
)

data class LoginResponse(
    val success: Boolean,
    val message: String,
    val data: UserData?
)

data class UserData(
    val userId: String,
    val name: String,
    val role: Int,
    val memberLevel: Int
)

// ==========================================
// 🟢 註冊用的包裹格式 (消除紅字的救命解藥 1)
// ==========================================
data class RegisterRequest(
    val userId: String,
    val password: String,
    val nickname: String,
    val role: Int,
    val phone: String
)

data class RegisterResponse(
    val success: Boolean,
    val message: String
)