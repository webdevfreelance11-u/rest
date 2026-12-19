// swift-tools-version:5.9
import PackageDescription

let package = Package(
    name: "RestaurantApp",
    platforms: [.iOS(.v16)],
    products: [.library(name: "RestaurantApp", targets: ["RestaurantApp"])],
    targets: [
        .target(name: "RestaurantApp", path: "Sources"),
        .testTarget(name: "RestaurantAppTests", dependencies: ["RestaurantApp"]),
    ]
)
