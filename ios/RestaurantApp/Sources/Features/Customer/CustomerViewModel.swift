import Foundation

@MainActor
final class CustomerViewModel: ObservableObject {
    @Published var dishes: [Dish] = []
    @Published var isLoading = true
    @Published var errorMessage: String?
    @Published var query = ""
    @Published var veg: String?
    @Published var cartCount = 0

    func load() async {
        isLoading = true; errorMessage = nil
        do {
            var comps = URLComponents(string: "catalog/menu")!
            var items: [URLQueryItem] = []
            if !query.isEmpty { items.append(URLQueryItem(name: "q", value: query)) }
            if let veg { items.append(URLQueryItem(name: "veg", value: veg)) }
            comps.queryItems = items
            dishes = try await APIClient.shared.request(comps.string ?? "catalog/menu")
        } catch { errorMessage = error.localizedDescription }
        isLoading = false
    }

    func add(_ dish: Dish) {
        guard dish.is_available else { return }
        cartCount += 1
    }
}
