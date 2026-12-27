rootProject.name = "Subrosa"

include(":app")
include(":sdk")
project(":sdk").projectDir = File(rootDir, "ScatterbrainSDK/scatterbrainSDK/")
include(":banner")
project(":banner").projectDir = File(rootDir, "MaterialBanner/library/")
include(":subrosaproto")
