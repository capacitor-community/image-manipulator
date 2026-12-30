// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "CapacitorCommunityImageManipulator",
    platforms: [.iOS(.v16)],
    products: [
        .library(
            name: "CapacitorCommunityImageManipulator",
            targets: ["ImageManipulatorPlugin"])
    ],
    dependencies: [
        .package(url: "https://github.com/ionic-team/capacitor.git", from: "9.0.0")
    ],
    targets: [
        .target(
            name: "ImageManipulatorPlugin",
            dependencies: [
                .product(name: "Capacitor", package: "capacitor")
            ],
            path: "ios/Sources/ImageManipulatorPlugin"),
        .testTarget(
            name: "ImageManipulatorPluginTests",
            dependencies: ["ImageManipulatorPlugin"],
            path: "ios/Tests/ImageManipulatorPluginTests")
    ]
)
