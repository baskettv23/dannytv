package com.dannytv.app.data

enum class Kind { LIVE, MOVIE, SERIES }

data class Stream(
    val id: String,
    val name: String,
    val url: String,
    val logo: String? = null,
    val group: String? = null,
    val kind: Kind = Kind.LIVE
)

data class Content(
    val live: List<Stream> = emptyList(),
    val movies: List<Stream> = emptyList(),
    val series: List<Stream> = emptyList(),
    val loading: Boolean = false,
    val error: String? = null
)
