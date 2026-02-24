package com.example.dailypulse.articles


import com.example.dailypulse.BaseViewModel
import com.rickclephas.kmp.nativecoroutines.NativeCoroutines
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers


class ArticlesViewModel: BaseViewModel() {

   private val _articleState: MutableStateFlow<ArticlesState> = MutableStateFlow(ArticlesState(loading = true ))

    @NativeCoroutines
    val articleState: StateFlow<ArticlesState> get() =_articleState
    init {
        getArticle()
    }

    private fun getArticle(){
        scope.launch {
            delay(1500)
            _articleState.emit(ArticlesState(error = "Something went wrong"))
            delay(1500)
            val readArticles=readArticles()

            _articleState.emit(ArticlesState(articles = readArticles))
        }
    }
    val dummyArticles = listOf(
        Articles(
            title = "Android 15: What's New for Developers",
            desc = "Android 15 brings performance improvements, better battery optimization, and enhanced privacy features for developers.",
            date = "2025-01-02",
            imageUrl = "https://www.wolters-cat-dog.de/media/4c/8b/e4/1706866207/WOLTERS_Funny_Dummy_Mood_web%20%281%29.webp"
        ),
        Articles(
            title = "Kotlin Multiplatform Explained",
            desc = "Kotlin Multiplatform allows you to share business logic across Android, iOS, and web applications efficiently.",
            date = "2024-12-28",
            imageUrl = "https://www.zooplus.co.uk/magazine/wp-content/uploads/2022/04/black-golden-retriever-with-a-blue-dummy-1536x1024.webp"
        ),
        Articles(
            title = "Best Practices for RecyclerView",
            desc = "Learn how to optimize RecyclerView performance using DiffUtil, ViewHolder patterns, and proper data handling.",
            date = "2024-12-20",
            imageUrl = "https://www.zooplus.co.uk/magazine/wp-content/uploads/2022/04/chihuahua-with-an-orange-dummy.webp"
        ),
        Articles(
            title = "CI/CD for Android Apps",
            desc = "Automate your Android app builds, tests, and releases using CI/CD pipelines like GitHub Actions and Bitrise.",
            date = "2024-12-10",
            imageUrl = "https://www.zooplus.co.uk/magazine/wp-content/uploads/2022/04/black-dog-with-an-orange-dummy.webp"
        ),
        Articles(
            title = "Handling Large Data in Android",
            desc = "Strategies to handle large datasets efficiently using Room, Paging 3, and background workers.",
            date = "2024-11-30",
            imageUrl = "https://www.zooplus.co.uk/magazine/wp-content/uploads/2025/11/AdobeStock_174933321.webp"
        )
    )
    suspend fun readArticles(): List<Articles> = dummyArticles


}