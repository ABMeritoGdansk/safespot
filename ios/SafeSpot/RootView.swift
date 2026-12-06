import SwiftUI

/// First on-device screen for the free Apple ID path.
/// Map, Firestore and optional note come next; remote push stays out of scope here.
struct RootView: View {
    var body: some View {
        NavigationStack {
            VStack(spacing: 16) {
                Text("SafeSpot")
                    .font(.largeTitle.bold())
                Text("Klient iOS do testów zespołu.\nInstalacja z Xcode na darmowym Apple ID.\nPowiadomienia push są poza tą ścieżką.")
                    .multilineTextAlignment(.center)
                    .foregroundStyle(.secondary)
                Text("Issue #27")
                    .font(.footnote)
                    .foregroundStyle(.tertiary)
            }
            .padding()
            .navigationTitle("Mapa")
        }
    }
}

#Preview {
    RootView()
}
