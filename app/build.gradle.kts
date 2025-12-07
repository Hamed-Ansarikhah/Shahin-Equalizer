plugins {
    id("com.android.application")
    id("androidx.baselineprofile")
}

android {
    namespace = "com.hooshafzar.shahineq"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.hooshafzar.shahineq"
        minSdk = 24
        targetSdk = 34
        versionCode = 15
        versionName = "1.7"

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
    signingConfigs {
        getByName("debug") {
            keyAlias = "android"
            keyPassword = "dofun8888"
            storeFile = file("../platform.jks")
            storePassword = "dofun8888"
        }
        create("release") {
            keyAlias = "android"
            keyPassword = "dofun8888"
            storeFile = file("../platform.jks")
            storePassword = "dofun8888"
        }
    }
}

dependencies {

    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.11.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.profileinstaller:profileinstaller:1.3.1")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")
    compileOnly(fileTree("libs"){include("*.jar")})
    compileOnly(fileTree("libs"){include("*.aar")})

}