plugins {
    id("com.android.application")
    id("com.github.kr328.gradle.zygote")
}

android {
    namespace = "com.example.mod"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.mod"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
}

zygote {
    packages("com.example.targetapp")

    zygisk {
        id = "my_zygisk_module"
        name = "My Zygisk Module"
        author = "YourName"
        description = "Java Zygisk module built with ZygoteLoader"
        entrypoint = "com.example.mod.Entrypoint"
        archiveName = "my-zygisk-module"
    }
}
