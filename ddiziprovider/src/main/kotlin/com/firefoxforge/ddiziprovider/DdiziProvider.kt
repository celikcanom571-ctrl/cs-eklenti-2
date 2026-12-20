package com.firefoxforge.ddiziprovider

import com.lagradost.cloudstream3.*
import com.lagradost.cloudstream3.utils.*

class DdiziProvider : MainAPI() {
    override var mainUrl = "https://www.ddizi.tel"
    override var name = "DdiziProvider"
    override val hasMainPage = true
    override var lang = "tr"
    override val supportedTypes = setOf(TvType.Movie, TvType.TvSeries)

    override suspend fun search(query: String): List<SearchResponse> = emptyList()

    override suspend fun load(url: String): LoadResponse {
        return newMovieLoadResponse(name, url, TvType.Movie, url) { this.posterUrl = null }
    }

    override suspend fun loadLinks(
        data: String,
        isCasting: Boolean,
        subtitleCallback: (SubtitleFile) -> Unit,
        callback: (ExtractorLink) -> Unit
    ): Boolean = false
}
