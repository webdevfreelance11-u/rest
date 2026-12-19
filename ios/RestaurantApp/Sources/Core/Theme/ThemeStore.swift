import SwiftUI

final class ThemeStore: ObservableObject {
    @Published var mode: String = UserDefaults.standard.string(forKey: "theme_mode") ?? "system"
    var scheme: ColorScheme? {
        switch mode { case "light": return .light; case "dark": return .dark; default: return nil }
    }
    func set(_ mode: String) {
        self.mode = mode
        UserDefaults.standard.set(mode, forKey: "theme_mode")
    }
}

enum AppColors {
    static let lightBg = Color(hex: 0xF7F4EF)
    static let darkBg = Color(hex: 0x14110F)
    static let brand = Color(hex: 0xB45309)
    static let brandDark = Color(hex: 0xF59E0B)
}

extension Color {
    init(hex: UInt32) {
        self.init(.sRGB,
                  red: Double((hex >> 16) & 0xFF) / 255,
                  green: Double((hex >> 8) & 0xFF) / 255,
                  blue: Double(hex & 0xFF) / 255,
                  opacity: 1)
    }
}
