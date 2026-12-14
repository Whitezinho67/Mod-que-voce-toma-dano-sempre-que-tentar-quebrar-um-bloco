pluginManagement {
	repositories {
		maven {
			name = "Fabric"
			url = uri("https://maven.fabricmc.net/")
		}
		mavenCentral()
		gradlePluginPortal()
	}
	val loom_version: String by settings
	plugins {
		id("net.fabricmc.fabric-loom-remap") version loom_version
	}
}

rootProject.name = "lowmine"