package com.dannytv.app.data

import com.dannytv.app.core.Net
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject

class XtreamClient(private val base: String, private val user: String, private val pass: String) {

    private fun api(action: String) =
        "$base/player_api.php?username=$user&password=$pass&action=$action"

    private suspend fun arr(url: String): List<JSONObject> = withContext(Dispatchers.IO) {
        val txt = Net.get(url)
        val a = JSONArray(txt)
        (0 until a.length()).map { a.getJSONObject(it) }
    }

    suspend fun live(): List<Stream> = arr(api("get_live_streams")).map {
        val id = it.getString("stream_id")
        Stream(id, it.optString("name"), "$base/live/$user/$pass/$id.m3u8",
            it.optString("stream_icon").ifBlank { null }, it.optString("category_id").ifBlank { null }, Kind.LIVE)
    }

    suspend fun vod(): List<Stream> = arr(api("get_vod_streams")).map {
        val id = it.getString("stream_id")
        val ext = it.optString("container_extension", "mp4")
        Stream(id, it.optString("name"), "$base/movie/$user/$pass/$id.$ext",
            it.optString("stream_icon").ifBlank { null }, it.optString("category_id").ifBlank { null }, Kind.MOVIE)
    }

    suspend fun series(): List<Stream> = arr(api("get_series")).map {
        val id = it.getString("series_id")
        Stream(id, it.optString("name"), "$base/series/$user/$pass/$id.mp4",
            it.optString("cover").ifBlank { null }, it.optString("category_id").ifBlank { null }, Kind.SERIES)
    }
}
