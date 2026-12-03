package com.example.playlist_maker_android_mikhaylovaangelina.domain.impl
import com.example.playlist_maker_android_mikhaylovaangelina.domain.api.TrackSearchInteractor
import com.example.playlist_maker_android_mikhaylovaangelina.domain.api.TracksRepository

class TrackSearchInteractorImpl(private val repository: TracksRepository) : TrackSearchInteractor {

    override fun searchTracks(expression: String): List<Track> {
        return repository.searchTracks(expression)
    }
}