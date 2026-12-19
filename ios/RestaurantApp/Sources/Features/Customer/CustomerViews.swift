import SwiftUI

struct AppRootView: View {
    @State private var tab = 0
    var body: some View {
        TabView(selection: $tab) {
            HomeView().tabItem { Label("Home", systemImage: "house") }.tag(0)
            MenuView().tabItem { Label("Menu", systemImage: "menucard") }.tag(1)
            OffersView().tabItem { Label("Offers", systemImage: "tag") }.tag(2)
            CartView().tabItem { Label("Cart", systemImage: "cart") }.tag(3)
            AccountView().tabItem { Label("Account", systemImage: "person") }.tag(4)
        }
        .tint(.orange)
    }
}

struct HomeView: View {
    var body: some View {
        NavigationStack {
            ScrollView {
                VStack(alignment: .leading, spacing: 16) {
                    Text("Hot pizza & fast food, made fast.")
                        .font(.custom("Fraunces", size: 30, relativeTo: .largeTitle)).bold()
                    LazyVGrid(columns: [GridItem(.flexible()), GridItem(.flexible())]) {
                        ForEach(["Pizza", "Burgers", "Sides", "Deals"], id: \.self) { Text($0).pill }
                    }
                    Text("Earn points on every order · 1 point per Rs. 1,000")
                    Text("Open today · 11:00 AM – 11:00 PM (PKT)")
                    NavigationLink("Order now") { MenuView() }.buttonStyle(.borderedProminent)
                }.padding()
            }.navigationTitle("Home")
        }
    }
}

struct MenuView: View {
    @StateObject private var vm = CustomerViewModel()
    var body: some View {
        NavigationStack {
            VStack {
                TextField("Search dishes", text: $vm.query)
                    .textFieldStyle(.roundedBorder).padding(.horizontal)
                    .onChange(of: vm.query) { Task { await vm.load() } }
                HStack {
                    Button("All") { vm.veg = nil; Task { await vm.load() } }
                    Button("Veg") { vm.veg = "veg"; Task { await vm.load() } }
                    Button("Non-veg") { vm.veg = "nonveg"; Task { await vm.load() } }
                }
                if vm.isLoading { ProgressView() }
                else if let err = vm.errorMessage { ContentUnavailableView("Error", systemImage: "exclamationmark.triangle", description: Text(err)) }
                else {
                    List(vm.dishes) { dish in
                        HStack {
                            AsyncImage(url: URL(string: dish.image_url ?? "")) { image in image.resizable() } placeholder: { Color.gray.opacity(0.2) }
                                .frame(width: 64, height: 64).clipShape(RoundedRectangle(cornerRadius: 8))
                            VStack(alignment: .leading) {
                                Text(dish.name).font(.headline)
                                Text(dish.description ?? "").font(.caption).lineLimit(2)
                                Text("Rs. \(String(format: "%.2f", dish.price))").foregroundStyle(.orange)
                            }
                            Spacer()
                            Button("Add") { vm.add(dish) }.disabled(!dish.is_available).buttonStyle(.bordered)
                        }
                    }.listStyle(.plain)
                }
            }.navigationTitle("Menu")
            .task { await vm.load() }
        }
    }
}

struct OffersView: View {
    let codes = ["WELCOME10 – 10% off", "FREESHIP – Free delivery", "FAMILY500 – Rs. 500 off"]
    var body: some View {
        NavigationStack { List(codes, id: \.self) { code in
            HStack { Text(code); Spacer(); Button("Copy") { UIPasteboard.general.string = code } }
        }.navigationTitle("Offers") }
    }
}

struct CartView: View {
    var body: some View {
        NavigationStack { VStack(spacing: 16) {
            Text("Your cart").font(.custom("Fraunces", size: 26))
            Text("Totals are calculated by the server at checkout.")
            NavigationLink("Proceed to checkout") { CheckoutView() }.buttonStyle(.borderedProminent)
        }.padding().navigationTitle("Cart") }
    }
}

struct CheckoutView: View {
    @State private var type = "takeaway"
    @State private var name = ""
    @State private var phone = ""
    var body: some View {
        Form {
            Picker("Order type", selection: $type) {
                Text("Dine-in").tag("dinein"); Text("Takeaway").tag("takeaway"); Text("Delivery").tag("delivery")
            }
            TextField("Name", text: $name); TextField("Phone", text: $phone)
            if type == "delivery" { TextField("Delivery address", text: $name) }
            Text("Payment: Cash on delivery"); Text("Online payment — coming soon").foregroundStyle(.secondary)
            Button("Place order") {}.buttonStyle(.borderedProminent)
        }.navigationTitle("Checkout")
    }
}

struct AccountView: View {
    var body: some View {
        NavigationStack { List {
            NavigationLink("Log in / Register") { AuthView(isAdmin: false) }
            NavigationLink("My orders") { OrdersView() }
            NavigationLink("Loyalty") { Text("Points and tiers from server") }
            NavigationLink("Staff login") { AuthView(isAdmin: true) }
        }.navigationTitle("Account") }
    }
}

struct AuthView: View {
    let isAdmin: Bool
    @State private var email = ""
    @State private var password = ""
    var body: some View {
        Form {
            TextField("Email", text: $email).textInputAutocapitalization(.never)
            SecureField("Password", text: $password)
            Button(isAdmin ? "Staff log in" : "Log in") {}.buttonStyle(.borderedProminent)
            Text("Forgot password?").foregroundStyle(.secondary)
        }.navigationTitle(isAdmin ? "Staff login" : "Login")
    }
}

struct OrdersView: View {
    let statuses = ["Pending", "Preparing", "Ready", "Delivered", "Cancelled"]
    var body: some View {
        List(statuses, id: \.self) { s in HStack { Text("Order"); Spacer(); Text(s).foregroundStyle(.orange) } }
            .navigationTitle("Orders")
    }
}
