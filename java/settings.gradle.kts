rootProject.name = "parrot"

include(":base_code")
include(":solution")

pluginManagement {
    val spotless_version: String by settings
    plugins {
        id("com.diffplug.spotless") version spotless_version
    }
}