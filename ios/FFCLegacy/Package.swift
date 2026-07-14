// swift-tools-version: 5.9
import PackageDescription

let package = Package(
    name: "FundlyFarmcredit",
    platforms: [.iOS(.v17)],
    products: [
        .library(name: "FundlyFarmcredit", targets: ["FundlyFarmcredit"]),
        .library(name: "FFCWidget", targets: ["FFCWidget"])
    ],
    dependencies: [],
    targets: [
        .target(
            name: "FundlyFarmcredit",
            path: "Sources",
            exclude: ["Widget"]
        ),
        // WidgetKit extension target — deploy as a separate app extension in Xcode.
        // Requires Associated Domains (applinks:fundly-farmcredit-ffc.app) entitlement and
        // BGTaskSchedulerPermittedIdentifiers in Info.plist for the host app.
        .target(
            name: "FFCWidget",
            dependencies: ["FundlyFarmcredit"],
            path: "Sources/Widget"
        ),
        .testTarget(
            name: "FundlyFarmcreditTests",
            dependencies: ["FundlyFarmcredit", "FFCWidget"],
            path: "Tests"
        )
    ]
)
