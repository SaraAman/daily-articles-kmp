package com.example.dailypulse.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.dailypulse.articles.Articles
import com.example.dailypulse.articles.ArticlesViewModel
import org.jetbrains.annotations.Async

@Composable
fun ArticlesScreen(articlesViewModel: ArticlesViewModel,){
    val articlesState=articlesViewModel.articleState.collectAsState()
    Column{
        Appbar()
        if(articlesState.value.loading)
            loader()
        if(articlesState.value.error!=null)
            ErrorMessage(articlesState.value.error)
        if(articlesState.value.articles.isNotEmpty())
            ArticleListView(articlesViewModel.articleState.value.articles
            )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Appbar() {
    TopAppBar(title ={Text(text = "Articles")} )
}
@Composable
fun ArticleListView(articles: List<Articles>) {
    LazyColumn(modifier = Modifier.fillMaxSize()){
        items(articles){article->
            ArticleItemView(article=article)

        }
    }
}

@Composable
fun ArticleItemView(article: Articles) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        AsyncImage(
            model = article.imageUrl,
            contentDescription = null,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = article.title,
            style = TextStyle(
                fontWeight = FontWeight.Bold,
                fontSize = 22.sp 
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = article.desc)

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = article.date,
            style = TextStyle(color = Color.Gray),
            modifier = Modifier.align(Alignment.End)
        )

        Spacer(modifier = Modifier.height(4.dp))
    }

}


@Composable
 fun loader() {
   Box(modifier = Modifier.fillMaxSize(),
       contentAlignment = Alignment.Center){
       CircularProgressIndicator(Modifier.width(64.dp), color = MaterialTheme.colorScheme.surfaceVariant,
           trackColor = MaterialTheme.colorScheme.secondary,)
   }
}
@Composable
fun ErrorMessage(message: String?) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        if (message != null) {
            Text(
                text = message,
                style = TextStyle(
                    fontSize = 28.sp,
                    textAlign = TextAlign.Center
                )
            )
        }
    }
}


