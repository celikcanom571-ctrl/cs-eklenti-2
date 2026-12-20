package com.firefoxforge.ddizi

import com.lagradost.cloudstream3.*
import com.lagradost.cloudstream3.utils.*

class Ddizi : MainAPI() {
    override var mainUrl = "https://www.ddizi.tel"
    override var name = "Ddizi"
    override val hasMainPage = true
    override var lang = "tr"
    override val supportedTypes = setOf(TvType.Movie, TvType.TvSeries)

    override suspend fun search(query: String): List<SearchResponse> {
        return emptyList()
    }

    override suspend fun load(url: String): LoadResponse? {
        return newMovieLoadResponse(name, url, TvType.Movie, url) {}
    }

    override suspend fun loadLinks(data: String, isCasting: Boolean, subtitleCallback: (SubtitleFile) -> Unit, callback: (ExtractorLink) -> Unit): Boolean {
        return false
    }
}
