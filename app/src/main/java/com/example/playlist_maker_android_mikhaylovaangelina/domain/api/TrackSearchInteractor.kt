package com.example.playlist_maker_android_mikhaylovaangelina.domain.api

interface TrackSearchInteractor {
    fun searchTracks(expression: String): List<Track>
}