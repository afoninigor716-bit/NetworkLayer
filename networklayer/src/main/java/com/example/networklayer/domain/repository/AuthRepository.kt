package com.example.networklayer.domain.repository

import com.example.networklayer.domain.model.UserInfoModel

interface AuthRepository{
    suspend fun SignIn(mail: String, pass: String)
    suspend fun SignUp(mail: String, pass: String, userInfoModel: UserInfoModel)
    suspend fun LogOut()
}