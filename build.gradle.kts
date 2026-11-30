plugins {
	id("java")
}

val projectVersion: String by project

group = "delta.vio.whitelist"
version = projectVersion

val jsonVersion: String by project

java {
	toolchain.languageVersion.set(JavaLanguageVersion.of(8))
}

repositories {
	mavenLocal()
	mavenCentral()
	maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
	compileOnly("com.destroystokyo.paper:paper-api:1.16.5-R0.1-SNAPSHOT")
}

tasks {
	processResources {
		filesMatching("plugin.yml") {
			expand("version" to projectVersion)
		}
	}

	withType<JavaCompile>() {
		options.encoding = "UTF-8"
	}

	withType<Javadoc>() {
		options.encoding = "UTF-8"
	}
}
