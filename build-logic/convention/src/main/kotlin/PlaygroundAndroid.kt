import com.android.build.api.dsl.CommonExtension
import org.gradle.api.JavaVersion

internal fun CommonExtension.configurePlaygroundAndroid() {
    // compileSdk 37、minSdk 26、Java 11 对齐本机已安装平台。AGP 升级后要在 Android Studio 里再编一次。
    compileSdk = 37
    defaultConfig.minSdk = 26
    compileOptions.sourceCompatibility = JavaVersion.VERSION_11
    compileOptions.targetCompatibility = JavaVersion.VERSION_11
    buildFeatures.compose = true
}
