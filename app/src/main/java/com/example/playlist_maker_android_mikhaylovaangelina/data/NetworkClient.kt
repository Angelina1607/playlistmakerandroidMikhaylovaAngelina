package com.example.playlist_maker_android_mikhaylovaangelina.data
import com.example.playlist_maker_android_mikhaylovaangelina.data.dto.BaseResponse

interface NetworkClient {
    fun doRequest(dto: Any): BaseResponse
}