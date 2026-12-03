package com.example.playlist_maker_android_mikhaylovaangelina.domain.api

interface TracksRepository {
    fun searchTracks(expression: String): List<Track>
}