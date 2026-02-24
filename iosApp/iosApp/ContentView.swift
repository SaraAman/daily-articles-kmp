//
//  ContentView.swift
//  iosApp
//
//  Created by Abdul Rehman on 20/12/2025.
//
import SwiftUI

struct ContentView: View {
    var body: some View {
        ArticlesScreen(viewModel: .init())
    }
}

struct ContentView_Previews: PreviewProvider {
    static var previews: some View {
        ContentView()
    }
}
