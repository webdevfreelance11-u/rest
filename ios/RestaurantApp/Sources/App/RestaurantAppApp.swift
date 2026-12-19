import SwiftUI

@main
struct RestaurantAppApp: App {
    @StateObject private var theme = ThemeStore()
    var body: some Scene {
        WindowGroup {
            AppRootView()
                .environmentObject(theme)
                .preferredColorScheme(theme.scheme)
        }
    }
}
