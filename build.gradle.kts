plugins {
	id("net.fabricmc.fabric-loom-remap")
	id("maven-publish")
}

version = project.property("version") as String
group = project.property("group") as String

base {
	archivesName.set(project.property("archives_base_name") as String)
}

repositories {
}

loom {
	splitEnvironmentSourceSets()

	mods {
		create("lowmine") {
			sourceSet(sourceSets["main"])
			sourceSet(sourceSets["client"])
		}
	}
}

dependencies {
	minecraft("com.mojang:minecraft:${project.property("minecraft_version")}")
	mappings("net.fabricmc:yarn:${project.property("yarn_mappings")}:v2")
	modImplementation("net.fabricmc:fabric-loader:${project.property("loader_version")}")
	modImplementation("net.fabricmc.fabric-api:fabric-api:${project.property("fabric_api_version")}")
}

tasks.processResources {
	val modVersion = project.version.toString()
	inputs.property("version", modVersion)

	filesMatching("fabric.mod.json") {
		expand("version" to modVersion)
	}
}

tasks.withType<JavaCompile>().configureEach {
	options.release.set(21)
}

java {
	withSourcesJar()

	sourceCompatibility = JavaVersion.VERSION_21
	targetCompatibility = JavaVersion.VERSION_21
}

tasks.jar {
	val archiveName = base.archivesName.get()
	inputs.property("archivesName", archiveName)

	from("LICENSE") {
		rename { "${it}_$archiveName" }
	}
}

publishing {
	publications {
		create<MavenPublication>("mavenJava") {
			from(components["java"])
		}
	}
}