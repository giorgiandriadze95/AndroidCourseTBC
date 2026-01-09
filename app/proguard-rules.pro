# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile

# --- Hilt ---
-keep class * implements dagger.hilt.EntryPoint
-keep class * implements dagger.hilt.InstallIn
-keep @dagger.hilt.android.HiltAndroidApp class *
-keepclassmembers class * {
    @dagger.hilt.android.AndroidEntryPoint *;
}
-keepclassmembers class * {
    @dagger.hilt.android.lifecycle.HiltViewModel *;
}
-keepclassmembers class * {
    @javax.inject.Inject *;
}

# --- Moshi ---
-keep @com.squareup.moshi.JsonClass class * { *; }
-keepclassmembers class * {
    @com.squareup.moshi.Json *;
}
-dontwarn okio.**

# --- Glide ---
-keep public class * implements com.bumptech.glide.module.GlideModule
-keep public class * extends com.bumptech.glide.module.AppGlideModule
-keep public enum com.bumptech.glide.load.ImageHeaderParser$ImageType {
  *;
}
