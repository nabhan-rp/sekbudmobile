package com.example.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
object HomeRoute

@Serializable
data class CategoryListRoute(val sectionKey: String)

@Serializable
data class ArticleDetailRoute(val articleId: String)

@Serializable
object AnnouncementRoute

@Serializable
object MakalahPdfRoute

@Serializable
data class InfoPageRoute(val pageId: String)

@Serializable
object SearchRoute
