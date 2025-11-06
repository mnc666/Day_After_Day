plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

android {
    namespace = "com.example.day_after_day"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.day_after_day"
        minSdk = 24
        targetSdk = 35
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
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures{
        viewBinding = true
    }
    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {
    implementation(libs.appcompat)
    implementation(libs.material)
    implementation(libs.activity)
    implementation(libs.constraintlayout)
    implementation(libs.core.ktx)
    implementation(libs.paging.runtime)
    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)
    // ViewPager2
    implementation ("androidx.viewpager2:viewpager2:1.0.0")

    // Retrofit网络请求
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation ("com.squareup.retrofit2:converter-gson:2.9.0")
    implementation ("com.squareup.okhttp3:logging-interceptor:4.11.0")

    // ExoPlayer视频播放
    implementation ("com.google.android.exoplayer:exoplayer:2.19.1")
    implementation ("com.google.android.exoplayer:exoplayer-core:2.19.1")
    implementation ("com.google.android.exoplayer:exoplayer-ui:2.19.1")

    // 生命周期组件
    implementation ("androidx.lifecycle:lifecycle-viewmodel-ktx:2.6.2")
    implementation ("androidx.lifecycle:lifecycle-livedata-ktx:2.6.2")

    //Glide库加载图片和视频
    implementation("com.github.bumptech.glide:glide:4.13.2")
    //视频播放
    implementation ("io.github.carguo:gsyvideoplayer:11.1.0")

    // RxJava 3 (推荐使用最新版本)
    implementation ("io.reactivex.rxjava3:rxjava:3.1.8")

// RxAndroid (Android主线程调度器)
    implementation ("io.reactivex.rxjava3:rxandroid:3.0.2")

// RxJava与Retrofit适配器
    implementation ("com.squareup.retrofit2:adapter-rxjava3:2.9.0")

// RxJava与Paging 3集成
    implementation ("androidx.paging:paging-rxjava3:3.0.0")
    // RxLifecycle (生命周期管理)
    implementation ("com.trello.rxlifecycle4:rxlifecycle:4.0.2")
    implementation ("com.trello.rxlifecycle4:rxlifecycle-android:4.0.2")
    implementation ("com.trello.rxlifecycle4:rxlifecycle-components:4.0.2")

    //circleview
    implementation ("de.hdodenhof:circleimageview:3.1.0")
    //phonewindow
    implementation ("com.github.chrisbanes:PhotoView:2.3.0")
    //滑动面板
    implementation ("com.sothree.slidinguppanel:library:3.4.0")
    //Room
    implementation ("androidx.room:room-runtime:2.5.0")
    annotationProcessor ("androidx.room:room-compiler:2.5.0")
}