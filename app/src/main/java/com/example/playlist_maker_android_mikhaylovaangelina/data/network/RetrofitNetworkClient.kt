package com.example.playlist_maker_android_mikhaylovaangelina.data.network
import com.example.playlist_maker_android_mikhaylovaangelina.data.NetworkClient
import com.example.playlist_maker_android_mikhaylovaangelina.data.dto.BaseResponse
import com.example.playlist_maker_android_mikhaylovaangelina.data.dto.TrackSearchResponse

class RetrofitNetworkClient : NetworkClient {
    override fun doRequest(dto: Any): BaseResponse {
        return TrackSearchResponse(listOf())
    }
}