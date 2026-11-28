plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
//    id("proguard")
    //kotlin("plugin.lombok") version "1.8.10"
    //id("io.freefair.lombok") version "9.2.0"
//    id("io.github.sgtsilvio.gradle.proguard") version "0.9.0"
//    alias(libs.plugins.proguard)
//    id("proguard")
}

buildscript {
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral() // For the ProGuard Gradle Plugin and anything else.
    }
    dependencies {
        classpath (libs.gradle)
//        classpath(libs.proguard.gradle) // The ProGuard Gradle plugin.
    }
}

android {
    namespace = "me.zerog.tets2huclicker"
    compileSdk {
        version = release(36)
    }

    defaultConfig {
        applicationId = "me.zerog.tets2huclicker"
        minSdk = 29
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("debug")
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildToolsVersion = "36.1.0"
    kotlinOptions {
        jvmTarget = "17"
    }
}

//proguard {
//    configurations {
//        register("release") {
//            defaultConfiguration("proguard-android-optimize.txt")
//            configuration("proguard-project.txt")
//        }
//    }
//}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.activity)
    implementation(libs.androidx.constraintlayout)
//    implementation(libs.proguard.gradle)
//    classpath("com.android.tools.build:gradle:x.y.z")  // The Android Gradle plugin.
    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)

    implementation(libs.androidx.datastore.preferences.core)
    implementation(libs.androidx.datastore.preferences.rxjava3)

    //compileOnly(libs.lombok)
    //annotationProcessor(libs.lombok)

    implementation(libs.gson)
}
//
//tasks.register("proguardJar", proguard.taskClass) {
//    addInput {
//        classpath.from(tasks.build)
//    }
//    addOutput {
//        archiveFile.set(base.libsDirectory.file("${project.name}-${project.version}-proguarded.jar"))
//    }
//    jdkModules.add("java.base")
//    mappingFile.set(base.libsDirectory.file("${project.name}-${project.version}-mapping.txt"))
//
//    rules.addAll(
//        "-dontoptimize",
//        "-dontwarn !org.example.**",
//        "-flattenpackagehierarchy",
//        "-keep class org.example.Main { public static void main(java.lang.String[]); }",
//        "-keepattributes Signature,InnerClasses,*Annotation*"
//    )
//}