import XCTest
@testable import RestaurantApp

final class RestaurantAppTests: XCTestCase {
    func testThemeStoreDefaultsToSystem() {
        let store = ThemeStore()
        XCTAssertEqual(store.mode, UserDefaults.standard.string(forKey: "theme_mode") ?? "system")
    }
}
