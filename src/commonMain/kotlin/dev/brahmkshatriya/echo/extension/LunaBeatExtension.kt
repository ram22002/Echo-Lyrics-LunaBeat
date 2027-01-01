package dev.brahmkshatriya.echo.extension

import dev.brahmkshatriya.echo.Extension
import dev.brahmkshatriya.echo.dsl.extension
import dev.brahmkshatriya.echo.models.toFeedPage

/**
 * Echo Wasm entry point for LunaBeat.
 */
@Extension("echo_lyrics_lunabeat")
val echo_lyrics_lunabeat = extension {
    val endpoint by settings.text(
        key = LunaBeatSource.KEY_ENDPOINT,
        title = "Catalogue base URL",
        default = "",
        summary = "Leave blank for the public LunaBeat hub.",
    )
    val lyricsSettings = LyricsSettings(
        strings = mapOf(LunaBeatSource.KEY_ENDPOINT to { endpoint.value }),
        booleans = emptyMap(),
        ints = emptyMap(),
    )
    val source: LyricsSource = LunaBeatSource()

    lyrics {
        forTrack { track, _ ->
            source.search(http, track, lyricsSettings).toFeedPage()
        }
        load { lyrics ->
            val loaded = source.load(http, lyrics, lyricsSettings)
            if (loaded.content == null) throw LyricsException("No lyrics available for this candidate")
            loaded
        }
    }
}
