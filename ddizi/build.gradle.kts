plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.firefoxforge.ddizi"
    compileSdk = 34
}

cloudstream {
    description = "Ddizi - FirefoxForge v7.0"
    authors = listOf("celikcanom571-ctrl")
    language = "tr"
    status = 1
    tvTypes = listOf("Movie", "TvSeries")
    iconUrl = "https://www.google.com/s2/favicons?domain=https%3A%2F%2Fwww.ddizi.tel&sz=128"
}
