package com.example.networklayer.data.mapper

import com.example.networklayer.data.dto.UserInfoDto
import com.example.networklayer.domain.model.UserInfoModel

fun UserInfoDto.toDomain(): UserInfoModel{
    return UserInfoModel(
        id = this.id?: "",
        fullName = this.fullName,
        userName = this.userName,
        phone = this.phone
    )
}

fun UserInfoModel.toData(): UserInfoDto{
    return UserInfoDto(
        id = this.id.ifEmpty{null},
        fullName = this.fullName,
        userName = this.userName,
        phone = phone
    )
}