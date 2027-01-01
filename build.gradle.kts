plugins {
    id("dev.brahmkshatriya.echo.wasm") version "1.1.1"
}

echoExtensionRepo {
    packageId = "dev.brahmkshatriya.echo.extension.echo_lyrics_lunabeat"
    version = "1.1.1"
    versionCode = 2
    minEchoVersion = "0.1.0"
    author("ram22002", "https://github.com/ram22002")
    repoUrl = "https://github.com/ram22002/Echo-Lyrics-LunaBeat"
    license = "GPL-3.0"

    extension("echo_lyrics_lunabeat") {
        name = "LunaBeat"
        description = "LunaBeat TTML hub: a static, revisioned TTML catalogue."
        icon = "icon.png"
        tags("lyrics")

        permissions {
            http("2755337087.github.io")
        }
    }
}
