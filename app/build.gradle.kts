import com.google.gms.googleservices.GoogleServicesPlugin.MissingGoogleServicesStrategy

plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.kotlin.compose)
  alias(libs.plugins.google.devtools.ksp)
  alias(libs.plugins.secrets)
  alias(libs.plugins.google.services)
}

android {
  namespace = "com.example"
  compileSdk { version = release(36) { minorApiLevel = 1 } }

  defaultConfig {
    applicationId = "com.aistudio.dataforge.qrxmvd"
    minSdk = 24
    targetSdk = 36
    versionCode = 22
    versionName = "1.9.0"

    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

    // Google Sign-In web client ID. Supplied via the DEFAULT_WEB_CLIENT_ID
    // environment variable or Gradle property; empty by default so a fresh
    // clone compiles without google-services.json (sign-in stays disabled).
    val defaultWebClientId = System.getenv("DEFAULT_WEB_CLIENT_ID")
      ?: (project.findProperty("DEFAULT_WEB_CLIENT_ID") as String?)
      ?: ""
    buildConfigField(
      "String",
      "DEFAULT_WEB_CLIENT_ID",
      "\"" + defaultWebClientId.replace("\\", "\\\\").replace("\"", "\\\"") + "\""
    )
  }

  // Do not remove or modify these signingConfigs. They are necessary for building, installing,
  // and updating Android apps in AI Studio.
  signingConfigs {
    create("release") {
      val keystorePath = System.getenv("KEYSTORE_PATH") ?: "${rootDir}/my-upload-key.jks"
      storeFile = file(keystorePath)
      storePassword = System.getenv("STORE_PASSWORD")
      keyAlias = System.getenv("KEY_ALIAS")?.takeIf { it.isNotBlank() } ?: "upload"
      keyPassword = System.getenv("KEY_PASSWORD")
    }
  }

  buildTypes {
    release {
      isCrunchPngs = false
      isMinifyEnabled = true
      isShrinkResources = true
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
      // Do not remove or modify this signingConfig assignment. It is necessary for Android apps in
      // AI Studio.
      signingConfig = signingConfigs.getByName("release")
    }
    debug {
      // No custom signingConfig: AGP's standard debug key is used, so debug
      // builds work on a fresh clone and in CI without a repo-root
      // debug.keystore file. Tradeoff: debug APK signatures are per-machine,
      // which is fine because debug APKs are no longer published as releases.
    }
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
  buildFeatures {
    compose = true
    buildConfig = true
  }
  testOptions { unitTests { isIncludeAndroidResources = true } }
  dependenciesInfo {
    includeInApk = false
    includeInBundle = true
  }
}

// Configure the Secrets Gradle Plugin to use .env and .env.example files
// to match the convention used in Web projects.
secrets {
  propertiesFileName = ".env"
  defaultPropertiesFileName = ".env.example"
  ignoreList.add("FIREBASE_APPCHECK_DEBUG_TOKEN")
}

googleServices { missingGoogleServicesStrategy = MissingGoogleServicesStrategy.WARN }

// Some unused dependencies are commented out below instead of being removed.
// This makes it easy to add them back in the future if needed.
dependencies {
  implementation(platform(libs.androidx.compose.bom))
  implementation(platform(libs.firebase.bom))
  // implementation(libs.accompanist.permissions)
  implementation(libs.androidx.activity.compose)
  // implementation(libs.androidx.camera.camera2)
  // implementation(libs.androidx.camera.core)
  // implementation(libs.androidx.camera.lifecycle)
  // implementation(libs.androidx.camera.view)
  implementation(libs.androidx.compose.material.icons.core)
  implementation(libs.androidx.compose.material.icons.extended)
  implementation(libs.androidx.compose.material3)
  implementation(libs.androidx.compose.ui)
  implementation(libs.androidx.compose.ui.graphics)
  implementation(libs.androidx.compose.ui.tooling.preview)
  implementation(libs.androidx.core.ktx)
  // implementation(libs.androidx.datastore.preferences)
  implementation(libs.androidx.lifecycle.runtime.compose)
  implementation(libs.androidx.lifecycle.runtime.ktx)
  implementation(libs.androidx.lifecycle.viewmodel.compose)
  implementation(libs.androidx.navigation.compose)
  // implementation(libs.androidx.room.ktx)
  // implementation(libs.androidx.room.runtime)
  implementation(libs.coil.compose) // Legend legal photos, cache + fallback
  // implementation(libs.converter.moshi)
  implementation(libs.firebase.ai)
  implementation(libs.firebase.firestore)
  implementation(libs.firebase.auth)
  implementation(libs.androidx.credentials)
  implementation(libs.androidx.credentials.play.services)
  implementation(libs.googleid)
  implementation(libs.firebase.appcheck.recaptcha)
  debugImplementation(libs.firebase.appcheck.debug)
  implementation(libs.kotlinx.coroutines.android)
  implementation(libs.kotlinx.coroutines.core)
  // implementation(libs.logging.interceptor)
  // implementation(libs.moshi.kotlin)
  // implementation(libs.okhttp)
  // implementation(libs.play.services.location)
  // implementation(libs.retrofit)
  testImplementation(libs.androidx.compose.ui.test.junit4)
  testImplementation(libs.androidx.core)
  testImplementation(libs.androidx.junit)
  testImplementation(libs.junit)
  testImplementation(libs.kotlinx.coroutines.test)
  testImplementation(libs.robolectric)
  androidTestImplementation(platform(libs.androidx.compose.bom))
  androidTestImplementation(libs.androidx.compose.ui.test.junit4)
  androidTestImplementation(libs.androidx.espresso.core)
  androidTestImplementation(libs.androidx.junit)
  androidTestImplementation(libs.androidx.runner)
  debugImplementation(libs.androidx.compose.ui.test.manifest)
  debugImplementation(libs.androidx.compose.ui.tooling)
  // "ksp"(libs.androidx.room.compiler)
  // "ksp"(libs.moshi.kotlin.codegen)
}

// TEMP CI DIAGNOSTIC - REMOVE BEFORE MERGE
tasks.matching { it.name == "compileDebugKotlin" }.configureEach {
    doFirst {
        try {
            val compilerJar = fileTree(gradle.gradleUserHomeDir).matching {
                include("caches/modules-2/files-2.1/org.jetbrains.kotlin/kotlin-compiler-embeddable/**/*.jar")
            }.files.firstOrNull()
            println("::error::DIAG jar=" + (compilerJar?.name ?: "none"))
            if (compilerJar != null) {
                val compileTask = this as org.gradle.api.tasks.compile.AbstractCompile
                val cp = compileTask.classpath.files.joinToString(":") { it.absolutePath }
                val srcs = fileTree("src/main/java").matching { include("**/*.kt") }.files.map { it.absolutePath }
                val urlArray = java.lang.reflect.Array.newInstance(Class.forName("java.net.URL"), 1)
                java.lang.reflect.Array.set(urlArray, 0, compilerJar.toURI().toURL())
                val loader = Class.forName("java.net.URLClassLoader")
                    .getConstructor(urlArray.javaClass, ClassLoader::class.java)
                    .newInstance(urlArray, javaClass.classLoader) as ClassLoader
                val compilerClass = Class.forName("org.jetbrains.kotlin.cli.jvm.K2JVMCompiler", true, loader)
                val compiler = compilerClass.getDeclaredConstructor().newInstance()
                val out = Class.forName("java.io.ByteArrayOutputStream").getDeclaredConstructor().newInstance()
                val printStream = Class.forName("java.io.PrintStream")
                    .getConstructor(Class.forName("java.io.OutputStream"), Boolean::class.javaPrimitiveType, String::class.java)
                    .newInstance(out, true, "UTF-8")
                val args = (listOf("-cp", cp, "-d", "/tmp/diag-out", "-no-stdlib", "-no-reflect", "-jvm-target", "11") + srcs).toTypedArray()
                val execMethod = compilerClass.methods.first { it.name == "exec" && it.parameterCount == 2 }
                val result = execMethod.invoke(compiler, printStream, args)
                var shown = 0
                out.toString().lines().forEach { line ->
                    if ((line.startsWith("e:") || line.contains("error:")) && shown < 8) {
                        println("::error::DIAG " + line.replace("%", "%25").take(420))
                        shown++
                    }
                }
                println("::error::DIAG result=" + result + " shown=" + shown)
            }
        } catch (e: Exception) {
            println("::error::DIAG exception " + e.javaClass.simpleName + " " + (e.message ?: "").take(300))
        }
    }
}
