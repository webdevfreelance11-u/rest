import Foundation

/// Small async/await API client with token refresh.
final class APIClient {
    static let shared = APIClient()
    private let token = TokenStore.shared
    private let session = URLSession.shared

    private var baseURL: URL {
        #if DEBUG
        let s = Bundle.main.infoDictionary?["API_BASE_URL"] as? String ?? "https://site.khanit.tech/res/api/v1/"
        #else
        let s = Bundle.main.infoDictionary?["API_BASE_URL"] as? String ?? "https://site.khanit.tech/res/api/v1/"
        #endif
        return URL(string: s)!
    }

    func request<T: Decodable>(_ path: String, method: String = "GET",
                               body: Encodable? = nil, retry: Bool = true) async throws -> T {
        var req = URLRequest(url: baseURL.appendingPathComponent(path))
        req.httpMethod = method
        req.setValue("application/json", forHTTPHeaderField: "Content-Type")
        if let body { req.httpBody = try JSONEncoder().encode(body) }
        if let access = token.access(), !path.contains("auth/") {
            req.setValue("Bearer \(access)", forHTTPHeaderField: "Authorization")
            req.setValue(token.audience(), forHTTPHeaderField: "X-Auth-Audience")
        }
        let (data, response) = try await session.dataTask(for: req)
        guard let http = response as? HTTPURLResponse else { throw URLError(.badServerResponse) }
        if http.statusCode == 401 && retry, let refresh = token.refresh() {
            let ok = await refreshToken(refresh)
            if ok { return try await request(path, method: method, body: body, retry: false) }
            token.clear()
        }
        guard (200...299).contains(http.statusCode) else {
            let msg = (try? JSONDecoder().decode(ApiEnvelope<EmptyData>.self, from: data).error?.message) ?? "Request failed"
            throw NSError(domain: "api", code: http.statusCode, userInfo: [NSLocalizedDescriptionKey: msg])
        }
        let env = try JSONDecoder().decode(ApiEnvelope<T>.self, from: data)
        guard let value = env.data else { throw NSError(domain: "api", code: -1, userInfo: [NSLocalizedDescriptionKey: env.error?.message ?? "No data"]) }
        return value
    }

    private func refreshToken(_ refresh: String) async -> Bool {
        var req = URLRequest(url: baseURL.appendingPathComponent("auth/refresh"))
        req.httpMethod = "POST"; req.setValue("application/json", forHTTPHeaderField: "Content-Type")
        req.httpBody = try? JSONEncoder().encode(["refresh_token": refresh])
        guard let (data, resp) = try? await session.dataTask(for: req),
              let http = resp as? HTTPURLResponse, (200...299).contains(http.statusCode),
              let env = try? JSONDecoder().decode(ApiEnvelope<TokenPair>.self, from: data),
              let pair = env.data else { return false }
        token.save(access: pair.access_token, refresh: pair.refresh_token, audience: token.audience())
        return true
    }

    private struct EmptyData: Decodable {}
    private struct TokenPair: Decodable { let access_token: String; let refresh_token: String }
}
