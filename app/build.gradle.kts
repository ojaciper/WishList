plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.kotlin.compose)
  id("com.google.devtools.ksp")
}

android {
  namespace = "com.example.mywishlistapp"
  //    compileSdk {
  //        version = release(36) {
  //            minorApiLevel = 1
  //        }
  //    }
  compileSdk = 37

  defaultConfig {
    applicationId = "com.example.mywishlistapp"
    minSdk = 24
    targetSdk = 36
    versionCode = 1
    versionName = "1.0"

    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }

  buildTypes {
    release {
      optimization {
        enable = false
      }
    }
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
  buildFeatures {
    compose = true
  }
}

dependencies {
  val nav_versioin = "2.7.5"
  val compose_version = "1.6.0-alpha08"
  val room = "2.6.0"
  // room
  implementation("androidx.room:room-runtime:$room")
  implementation("androidx.room:room-ktx:$room")
  //    ksp("androidx.room:room-compiler:$room")

  implementation("androidx.navigation:navigation-compose:$nav_versioin")
  implementation("androidx.core:core-ktx:1.7.0")
  implementation("androidx.compose.ui:ui:$compose_version")
  implementation("androidx.compose.material:material:$compose_version")
  implementation("androidx.compose.ui:ui-tooling-preview:$compose_version")
  implementation("androidx.compose.material:material-icons-extended")
  implementation(platform(libs.androidx.compose.bom))
  implementation(libs.androidx.activity.compose)
  implementation(libs.androidx.compose.material3)
  implementation(libs.androidx.compose.ui)
  implementation(libs.androidx.compose.ui.graphics)
  implementation(libs.androidx.compose.ui.tooling.preview)
  implementation(libs.androidx.core.ktx)
  implementation(libs.androidx.lifecycle.runtime.ktx)
  testImplementation(libs.junit)
  androidTestImplementation(platform(libs.androidx.compose.bom))
  androidTestImplementation(libs.androidx.compose.ui.test.junit4)
  androidTestImplementation(libs.androidx.espresso.core)
  androidTestImplementation(libs.androidx.junit)
  debugImplementation(libs.androidx.compose.ui.test.manifest)
  debugImplementation(libs.androidx.compose.ui.tooling)
}
