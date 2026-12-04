# Modele czytane z Firestore zostają. Resztę R8 może skrócić.
-keep class pl.safespot.data.Sighting { *; }
-keep class pl.safespot.data.GeoPoint { *; }

# Wejścia z manifestu.
-keep class pl.safespot.SafeSpotApp { *; }
-keep class pl.safespot.MainActivity { *; }
-keep class pl.safespot.SpotMessagingService { *; }
