import java.util.Properties
plugins {
 alias(libs.plugins.android.application);alias(libs.plugins.kotlin.android)
 alias(libs.plugins.kotlin.compose);alias(libs.plugins.kotlin.serialization);alias(libs.plugins.ksp)
}
val localProps=Properties().apply { rootProject.file("local.properties").takeIf { it.exists() }?.inputStream()?.use { load(it) } }
fun prop(name:String)="\""+(localProps.getProperty(name) ?: "").replace("\\","\\\\").replace("\"","\\\"")+"\""
android {
 namespace="com.ruyaname.app";compileSdk=36
 defaultConfig {
  applicationId="com.ruyaname.app";minSdk=26;targetSdk=36;versionCode=1;versionName="1.0.0"
  buildConfigField("String","DREAM_API_BASE_URL",prop("DREAM_API_BASE_URL"))
  buildConfigField("String","SUPABASE_URL",prop("SUPABASE_URL"))
  buildConfigField("String","SUPABASE_ANON_KEY",prop("SUPABASE_ANON_KEY"))
 }
 buildFeatures { compose=true;buildConfig=true }
 compileOptions { sourceCompatibility=JavaVersion.VERSION_17;targetCompatibility=JavaVersion.VERSION_17 }
 kotlinOptions { jvmTarget="17" }
}
ksp { arg("room.schemaLocation", "$projectDir/schemas") }
dependencies {
 implementation(libs.core);implementation(libs.activity);implementation(platform(libs.compose.bom))
 implementation(libs.compose.ui);implementation(libs.compose.preview);implementation(libs.material3);implementation(libs.icons)
 implementation(libs.navigation);implementation(libs.lifecycle);implementation(libs.room.runtime);implementation(libs.room.ktx)
 ksp("androidx.room:room-compiler:${libs.versions.room.get()}")
 implementation(libs.datastore);implementation(libs.retrofit);implementation(libs.retrofit.scalars);implementation(libs.retrofit.gson)
 implementation(libs.serialization);implementation(libs.ads);implementation(libs.coroutines)
 testImplementation(libs.junit)
 debugImplementation(libs.compose.tooling)
}
