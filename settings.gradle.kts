pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
        maven(url = "https://" + "maven." + "kr328.app" + "/releases")
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        maven(url = "https://" + "maven." + "kr328.app" + "/releases")
    }
}

rootProject.name = "MyZygiskModule"
include(":app")
