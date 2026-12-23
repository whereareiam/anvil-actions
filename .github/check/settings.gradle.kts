// The project the checks run through the actions: one Paper server that one player joins.
pluginManagement {
    repositories {
        gradlePluginPortal()
        maven("https://registry.whereareiam.me/maven/packages")
        maven("https://repo.opencollab.dev/main/")
        maven("https://repo.opencollab.dev/maven-snapshots/")
    }
}

val anvilVersion = providers.environmentVariable("ANVIL_VERSION")
    .orElse(providers.gradleProperty("anvilVersion"))
    .get()

pluginManagement.resolutionStrategy.eachPlugin {
    if (requested.id.id == "me.whereareiam.anvil" || requested.id.id.startsWith("me.whereareiam.anvil."))
        useVersion(anvilVersion)
}

dependencyResolutionManagement {
    versionCatalogs {
        // Anvil's modules follow the version of its plugins above. Every other library belongs in
        // gradle/libs.versions.toml, where Dependabot reads it.
        create("anvilModules") {
            version("anvil", anvilVersion)
            library("protocol-mcprotocol", "me.whereareiam.anvil", "protocol-mcprotocol").versionRef("anvil")
        }
    }

    repositories {
        mavenCentral()
        maven("https://registry.whereareiam.me/maven/packages")
        maven("https://repo.opencollab.dev/main/")
        maven("https://repo.opencollab.dev/maven-snapshots/")
    }
}

rootProject.name = "anvil-actions-check"
