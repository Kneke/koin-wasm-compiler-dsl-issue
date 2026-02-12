import SwiftUI

@main
struct iOSApp: App {
    init() {
        InitDiIosKt.iOSInitDi()
    }

    var body: some Scene {
        WindowGroup {
            ContentView()
        }
    }
}