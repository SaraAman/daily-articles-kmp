
import SwiftUI
import shared

@MainActor
class ArticlesViewModelWrapper: ObservableObject {

    private let articlesViewModel = ArticlesViewModel()

    @Published var articlesState = ArticlesState(articles: [], loading: true, error: nil)

    func loadArticles() {
        articlesState = ArticlesState(articles: [], loading: true, error: nil)

        articlesViewModel.readArticles { [weak self] articles, error in
            guard let self = self else { return }

            DispatchQueue.main.async {
                if let error = error {
                    self.articlesState = ArticlesState(articles: [], loading: false, error: error.localizedDescription)
                } else if let articles = articles {
                    self.articlesState = ArticlesState(articles: articles, loading: false, error: nil)
                } else {
                    self.articlesState = ArticlesState(articles: [], loading: false, error: "Unknown error")
                }
            }
        }
    }
}
struct ArticlesScreen: View {

    @ObservedObject private(set) var viewModel = ArticlesViewModelWrapper()

    var body: some View {
        VStack {
            AppBar()

            if viewModel.articlesState.loading {
                Loader()
            }

            if let error = viewModel.articlesState.error {
                ErrorMessage(message: error)
            }

            if !viewModel.articlesState.articles.isEmpty {
                ScrollView {
                    LazyVStack(spacing: 10) {
                        ForEach(viewModel.articlesState.articles, id: \.title) { article in
                            ArticleItemView(article: article)
                        }
                    }
                }
            }
        }
        .onAppear {
            viewModel.loadArticles()
        }
    }
}
struct AppBar: View {
    var body: some View {
        Text("Articles")
            .font(.largeTitle)
            .fontWeight(.bold)
            .padding()
            .frame(maxWidth: .infinity, alignment: .leading)
    }
}

struct ArticleItemView: View {

    var article: Articles

    var body: some View {
        VStack(alignment: .leading, spacing: 8) {

            AsyncImage(url: URL(string: article.imageUrl)) { phase in
                if let image = phase.image {
                    image
                        .resizable()
                        .aspectRatio(contentMode: .fit)
                } else if phase.error != nil {
                    Text("Image Load Error")
                        .foregroundColor(.red)
                } else {
                    ProgressView()
                }
            }

            Text(article.title)
                .font(.title)
                .fontWeight(.bold)

            Text(article.desc)
                .font(.body)

            Text(article.date)
                .frame(maxWidth: .infinity, alignment: .trailing)
                .foregroundStyle(.gray)
        }
        .padding(16)
    }
}

struct Loader: View {
    var body: some View { ProgressView() }
}
struct ErrorMessage: View {
    var message: String

    var body: some View {
        Text(message)
            .font(.title)
    }
}


    
  
