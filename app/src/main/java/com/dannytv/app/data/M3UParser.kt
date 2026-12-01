package com.dannytv.app.data

object M3UParser {
    private val ATTR = Regex("([\\w-]+)=\"([^\"]*)\"")

    fun parse(raw: String): List<Stream> {
        val out = ArrayList<Stream>()
        var pending: Stream? = null

        raw.lineSequence().forEach { line ->
            val l = line.trim()
            when {
                l.startsWith("#EXTINF") -> {
                    val attrs = ATTR.findAll(l).associate { it.groupValues[1].lowercase() to it.groupValues[2] }
                    val name = l.substringAfterLast(",", "").trim()
                    val group = attrs["group-title"].orEmpty()
                    pending = Stream(
                        id = attrs["tvg-id"].orEmpty().ifBlank { name },
                        name = name.ifBlank { attrs["tvg-name"].orEmpty() },
                        url = "",
                        logo = attrs["tvg-logo"],
                        group = group.ifBlank { null },
                        kind = when {
                            group.contains("pel", true) || group.contains("vod", true) -> Kind.MOVIE
                            group.contains("serie", true) -> Kind.SERIES
                            else -> Kind.LIVE
                        }
                    )
                }
                l.isNotBlank() && !l.startsWith("#") && pending != null -> {
                    out += pending!!.copy(url = l)
                    pending = null
                }
            }
        }
        return out
    }
}
