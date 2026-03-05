plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.gms.google-services")
}

import org.gradle.external.javadoc.StandardJavadocDocletOptions

android {
    namespace = "com.example.listycitylab3"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.lab5_starter"
        minSdk = 24
        targetSdk = 33
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_1_8
        targetCompatibility = JavaVersion.VERSION_1_8
    }

    kotlinOptions {
        jvmTarget = "1.8"
    }
}

dependencies {

    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")

    // Firebase BOM (manages Firebase versions)
    implementation(platform("com.google.firebase:firebase-bom:34.3.0"))

    // Firestore
    implementation("com.google.firebase:firebase-firestore")

    // REQUIRED for Firestore 26.x+
    implementation("androidx.datastore:datastore-preferences:1.1.1")

    testImplementation("org.junit.jupiter:junit-jupiter-api:5.0.1")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:5.0.1")
    androidTestImplementation("androidx.test.ext:junit:1.2.1")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.6.1")
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
}

tasks.register<Javadoc>("generateJavadocs") {
    group = "documentation"
    description = "Generates Javadocs for City and CityList."

    source(
        fileTree("src/main/java/com/example/listycity") {
            include("**/*.java")
        }
    )

    exclude("**/R.java", "**/BuildConfig.java")

    destinationDir = file("javadocs")

    (options as StandardJavadocDocletOptions).apply {
        addStringOption("Xdoclint:none", "-quiet")
        encoding = "UTF-8"
        charSet = "UTF-8"
    }
}
