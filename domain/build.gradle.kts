plugins {
    id("java-library")
    alias(libs.plugins.jetbrains.kotlin.jvm)
}
java {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
}
kotlin {
    compilerOptions {
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11
    }
}

dependencies {
    // ... другие зависимости, если они есть

    implementation(libs.kotlinx.coroutines.core.v180) // или более новая версия

    implementation("javax.inject:javax.inject:1")

    //Пагинация, не содержит привязки к андроид
    implementation("androidx.paging:paging-common:3.3.6")
}