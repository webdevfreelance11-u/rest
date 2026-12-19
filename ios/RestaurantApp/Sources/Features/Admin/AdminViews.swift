import SwiftUI

struct AdminRootView: View {
    let role: String
    private var tabs: [String] {
        switch role {
        case "Admin": return ["Dashboard", "Orders", "Menu", "Customers", "Promos", "Loyalty", "Reports", "Settings"]
        case "Manager": return ["Dashboard", "Orders", "Menu", "Customers", "Promos", "Loyalty", "Reports"]
        default: return ["Dashboard", "Orders"]
        }
    }
    var body: some View {
        TabView {
            ForEach(tabs, id: \.self) { tab in
                AdminTabView(name: tab).tabItem { Label(tab, systemImage: "square.grid.2x2") }
            }
        }
    }
}

struct AdminTabView: View {
    let name: String
    var body: some View {
        NavigationStack { VStack(spacing: 12) {
            Text(name).font(.custom("Fraunces", size: 28))
            Text("Staff tools backed by the shared JSON API.")
        }.navigationTitle(name) }
    }
}
