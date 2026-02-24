import UIKit
import SwiftUI
import ComposeApp


struct AboutListView: View {

    private struct RowItem: Hashable {
        let title: String
        let subtitle: String
    }

    private let items: [RowItem] = {
        let platform = Platform()
        
        platform.logSystemInfo()

        let result: [RowItem] = [
            RowItem(
                title: "Operating system",
                subtitle: "\(platform.osName) \(platform.osVersion)"
            ),
            RowItem(
                title: "Device ",
                subtitle: "\(platform.deviceModel)"
            ),
            RowItem(
                title: "Density",
                subtitle: "@\(platform.density)x"
            ),
        ]
        return result
    }()

    var body: some View {
        List(items, id: \.self) { item in
            VStack(alignment: .leading) {
                Text(item.title)
                    .font(.footnote)
                    .foregroundStyle(.secondary)
                Text(item.subtitle)
                    .font(.subheadline)
                    .foregroundStyle(.primary)
            }
            padding(.vertical,4)
        }
    }
}
#Preview{
    AboutListView()
}
