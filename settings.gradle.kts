pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "SkillCinema"
include(":app")
include(":domain")
include(":presentation:ui-home")
include(":data")
include(":data:network")
include(":common")
include(":presentation:ui-search")
include(":data:local")
include(":presentation:ui-profile")
include(":presentation:onboarding")
