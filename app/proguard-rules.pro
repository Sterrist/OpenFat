# kotlinx.serialization and Room ship their own consumer rules.

# ML Kit находит компоненты через манифест и рефлексию, без этих правил в release сканер падает при создании клиента
-keep class com.google.mlkit.** { *; }
-keep class com.google.android.gms.internal.mlkit_vision_barcode.** { *; }
-keep class com.google.android.gms.internal.mlkit_vision_common.** { *; }
-keep class com.google.android.gms.internal.mlkit_common.** { *; }
-keep class com.google.firebase.components.** { *; }
-dontwarn com.google.mlkit.**
