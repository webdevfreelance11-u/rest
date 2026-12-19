import Foundation
import Security

/// Keychain-backed tokens. Never stored in UserDefaults or source.
final class TokenStore {
    static let shared = TokenStore()
    private let service = "com.example.restaurantapp.auth"

    func save(access: String, refresh: String, audience: String) {
        set(access, key: "access"); set(refresh, key: "refresh"); set(audience, key: "audience")
    }
    func access() -> String? { get("access") }
    func refresh() -> String? { get("refresh") }
    func audience() -> String { get("audience") ?? "customer" }
    func clear() { ["access", "refresh", "audience"].forEach { delete($0) } }

    private func query(_ key: String) -> [String: Any] {
        [kSecClass as String: kSecClassGenericPassword,
         kSecAttrService as String: service,
         kSecAttrAccount as String: key] as [String: Any]
    }
    private func set(_ value: String, key: String) {
        let data = Data(value.utf8)
        let q = query(key)
        SecItemDelete(q as CFDictionary)
        var add = q
        add[kSecValueData as String] = data
        SecItemAdd(add as CFDictionary, nil)
    }
    private func get(_ key: String) -> String? {
        var q = query(key)
        q[kSecReturnData as String] = true
        q[kSecMatchLimit as String] = kSecMatchLimitOne
        var item: CFTypeRef?
        guard SecItemCopyMatching(q as CFDictionary, &item) == errSecSuccess,
              let data = item as? Data else { return nil }
        return String(data: data, encoding: .utf8)
    }
    private func delete(_ key: String) { SecItemDelete(query(key) as CFDictionary) }
}
