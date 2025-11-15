package com.example.panaderia.data.repository

import com.example.panaderia.data.model.AuthResponse
import com.example.panaderia.data.model.UserLoginRequest
import com.example.panaderia.data.model.UserRegisterRequest
import com.example.panaderia.data.model.UserResponse
import com.example.panaderia.data.model.Discount
import com.example.panaderia.network.RetrofitClient

class UserRepository {

    suspend fun register(request: UserRegisterRequest): Result<UserResponse> {
        return try {
            val res = RetrofitClient.apiService.registroUsuario(request)
            Result.success(res)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun login(request: UserLoginRequest): Result<AuthResponse> {
        return try {
            val res = RetrofitClient.apiService.loginUsuario(request)
            Result.success(res)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getDiscounts(userId: String): Result<List<Discount>> {
        return try {
            val res = RetrofitClient.apiService.obtenerDescuentos(userId)
            Result.success(res)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

