package com.example.networklayer.data.repository

import android.util.Log
import com.example.networklayer.data.mapper.toData
import com.example.networklayer.data.network.SupaBase
import com.example.networklayer.domain.model.UserInfoModel
import com.example.networklayer.domain.repository.AuthRepository
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.auth.status.SessionSource
import io.github.jan.supabase.auth.user.UserInfo
import io.github.jan.supabase.postgrest.from


class AuthRepositoryImpl() : AuthRepository{
    private val supabase = SupaBase.supabase
//    private suspend fun userAuthId(): String {
//        supabase.auth.awaitInitialization()
//        val userId = supabase.auth.currentUserOrNull()?.id
//        return userId ?: throw IllegalStateException("UserId error")
//    }


    override suspend fun SignIn(mail: String, pass: String){
        try{
            supabase.auth.signInWith(Email){
                email = mail
                password = pass
            }
        } catch (e: Exception){
            Log.e("DATA Layer", e.message.toString())
            throw Exception(e.message.toString())
        }
    }

    override suspend fun SignUp(mail: String, pass: String, userInfoModel: UserInfoModel){
        try{
            supabase.auth.signUpWith(Email){
                email = mail
                password = pass
            }

            val userData = userInfoModel.toData()

            supabase.from("UsersInfo").insert(userData)

            Log.i("DATA Layer", "Successfully signed up")

        } catch (e: Exception){
            Log.e("DATA Layer", e.message.toString())
            throw Exception(e.message.toString())
        }
    }

    override suspend fun LogOut() {
        supabase.auth.signOut()
        Log.i("DATA layer", "User is LOGGED OUT")
    }

}