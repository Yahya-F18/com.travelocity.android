// swift-tools-version: 5.7
// The swift-tools-version declares the minimum version of Swift required to build this package.

import PackageDescription

let package = Package(
    name: "ExpediaSharedData",
    products: [
        .library(
            name: "ExpediaSharedData",
            targets: ["ExpediaSharedData"]),
    ],
    dependencies: [
    ],
    targets: [
        .target(
            name: "ExpediaSharedData",
            dependencies: [],
            resources: [.process("Resources")])
    ]
)
