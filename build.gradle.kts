plugins {
    id("java")
    id("application")
    id("org.openjfx.javafxplugin") version "0.1.0"
    id("idea")
    id ("com.gradleup.shadow") version "9.3.0"
    id("maven-publish")
}
group = "xyz.razier"
version = "1"

publishing {
    publications {
        create<MavenPublication>("mavenJava") {
            from(components["java"])

            groupId = "xyz.razier"
            artifactId = "Ra_Implementation"
            version = "1.0.0"
        }
    }

    repositories {
        mavenLocal()  // 发布到本地Maven仓库（~/.m2/repository）
    }
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

idea {
    module {
        isDownloadSources = true
        isDownloadJavadoc = true // 如果你也想下载 Javadoc，可以设为 true
    }
}

repositories {
    mavenLocal()

    maven("https://repo.maven.apache.org/maven2")
    mavenCentral()
}

dependencies {
    //slf4j
    implementation("org.slf4j:slf4j-api:2.0.17")
    //logback
    implementation("ch.qos.logback:logback-classic:1.5.22")
    //snack
    implementation("org.yaml:snakeyaml:2.5")
    //gson
    implementation("com.google.code.gson:gson:2.10.1")
    //api
    implementation("dev.langchain4j:langchain4j:0.31.0")
    //xyz.razier.FL
    implementation("xyz.razier:FL:latest.release")

    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}