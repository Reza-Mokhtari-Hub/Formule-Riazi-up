# ==============================================================================
# ProGuard / R8 Rules for فرمول ریاضی (Formule Riazi)
# ==============================================================================

# Preserve line numbers and file attributes for clear stack traces while hiding original source filenames.
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Preserve Kotlin annotations & enum helper methods that R8 or runtime checks may inspect.
-keepattributes RuntimeVisibleAnnotations,RuntimeInvisibleAnnotations
-keepclassmembers enum * {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}

# AndroidX DataStore Preferences & Protobuf lite wire classes
-keepclassmembers class * extends androidx.datastore.preferences.protobuf.GeneratedMessageLite {
    <fields>;
}

# Keep Activity classes explicitly referenced from AndroidManifest / Intent filters
-keep class com.r.m.f.r.feature.home.HomeActivity { *; }
-keep class com.r.m.f.r.feature.settings.SettingsActivity { *; }
-keep class com.r.m.f.r.feature.learning.LearningModuleActivity { *; }
-keep class com.r.m.f.r.feature.reference.ReferenceSectionActivity { *; }