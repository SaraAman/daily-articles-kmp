package com.example.dailypulse.articles

data class ArticlesState (val articles : List<Articles> = emptyList(),
                          val loading : Boolean = false,
                          val error: String?= null
    )



