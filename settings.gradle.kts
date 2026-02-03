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

rootProject.name = "HomeworksTbc"
include(":app")
include(":core")
include(":core:data")
include(":core:domain")
include(":core:presentation")
include(":core-resource")
include(":feature:forms")
include(":feature:forms:presentation")
include(":feature:forms:domain")
include(":feature:forms:data")
include(":core-ui")
