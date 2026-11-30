// `pluginManagement` comes first, as Gradle documents for the settings file: the block governs how
// the plugins of the build script are resolved, so nothing may precede it.
pluginManagement {
  repositories {
    gradlePluginPortal()
    mavenCentral()
  }
}

dependencyResolutionManagement {
  repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
  repositories {
    // mavenLocal() carries the usual caveats -- no checksums, and a stale artifact silently
    // shadows the published one -- but it is how a change is tested across the Keypop modules
    // before being published. This module reads the Reader API from there when it is being
    // changed alongside.
    mavenLocal()
    mavenCentral()
    // The Reader API is consumed as a snapshot until its first release.
    maven {
      name = "centralSnapshots"
      url = uri("https://central.sonatype.com/repository/maven-snapshots/")
      mavenContent { snapshotsOnly() }
    }
  }
}

rootProject.name = "keypop-genericcard-kmp-api"
