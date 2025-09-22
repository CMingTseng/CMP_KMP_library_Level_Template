package idv.neo.app.level.template

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform