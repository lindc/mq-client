// Root aggregation project: no sources of its own. Every module declares its
// own targets and dependencies (see settings.gradle.kts for the list).
// The shared Kotlin/Compose plugins are resolved here once (`apply false`) so
// the subprojects' `alias(libs.plugins.*)` all reuse the same classloader —
// without this, Gradle warns that the Kotlin plugin gets loaded per-subproject.
plugins {
    alias(libs.plugins.kotlinMultiplatform) apply false
    alias(libs.plugins.composeMultiplatform) apply false
    alias(libs.plugins.composeCompiler) apply false
    // 以下两个被 convention 插件（mq.serialization / mq.sqldelight）按需 apply，
    // 这里登记版本，使消费工程能按 id 解析（与 gradle/plugins 的 build.gradle.kts 呼应）。
    alias(libs.plugins.kotlinSerialization) apply false
    alias(libs.plugins.sqldelight) apply false
}

// 版本号单一来源：gradle.properties 的 `version=...`。
// 发布时由 CI 用 `-Pversion=0.2.0` 覆盖（值来自 v0.2.0 tag）。
// `-P` 是 Gradle 属性，不是 JVM 系统属性，所以不能用 System.getProperty("version")。
val appVersion = providers.gradleProperty("version").getOrElse("0.2.0")

// 子项目默认不继承 root 的 version，这里统一注入，模块里直接读 project.version 即可。
allprojects {
    version = appVersion
}
