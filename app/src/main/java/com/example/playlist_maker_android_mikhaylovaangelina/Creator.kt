package com.example.playlist_maker_android_mikhaylovaangelina
import com.example.playlist_maker_android_mikhaylovaangelina.domain.api.TracksRepository
import com.example.playlist_maker_android_mikhaylovaangelina.domain.api.TrackSearchInteractor
import com.example.playlist_maker_android_mikhaylovaangelina.data.network.RetrofitNetworkClient
import com.example.playlist_maker_android_mikhaylovaangelina.data.network.TracksRepositoryImpl
import com.example.playlist_maker_android_mikhaylovaangelina.domain.impl.TrackSearchInteractorImpl

object Creator {
    private fun getTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(RetrofitNetworkClient())
    }

    fun provideTrackSearchInteractor(): TrackSearchInteractor {
        return TrackSearchInteractorImpl(getTracksRepository())
    }
}