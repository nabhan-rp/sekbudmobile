package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.model.InfoPageId
import com.example.model.SectionCategory
import com.example.ui.SekbudViewModel
import com.example.ui.components.SekbudDrawerContent
import com.example.ui.components.SekbudTopBar
import com.example.ui.components.openExternalUrl
import com.example.ui.navigation.AnnouncementRoute
import com.example.ui.navigation.ArticleDetailRoute
import com.example.ui.navigation.CategoryListRoute
import com.example.ui.navigation.HomeRoute
import com.example.ui.navigation.InfoPageRoute
import com.example.ui.navigation.MakalahPdfRoute
import com.example.ui.navigation.SearchRoute
import com.example.ui.screens.AnnouncementScreen
import com.example.ui.screens.ArticleDetailScreen
import com.example.ui.screens.CategoryListScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.InfoPageScreen
import com.example.ui.screens.MakalahPdfScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.SekolahKajianBudayaTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SekolahKajianBudayaTheme {
                SekbudApp()
            }
        }
    }
}

@Composable
fun SekbudApp(
    viewModel: SekbudViewModel = viewModel()
) {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val isHome = currentRoute == HomeRoute::class.qualifiedName

    val showMessage: (String) -> Unit = { msg ->
        scope.launch {
            snackbarHostState.showSnackbar(msg)
        }
    }

    val openUrl: (String) -> Unit = { url ->
        openExternalUrl(context, url, showMessage)
    }

    val navigateHome: () -> Unit = {
        navController.navigate(HomeRoute) {
            popUpTo(HomeRoute) { inclusive = false }
            launchSingleTop = true
        }
    }

    val navigateCategory: (SectionCategory) -> Unit = { section ->
        navController.navigate(CategoryListRoute(section.key))
    }

    val navigateAnnouncement: () -> Unit = {
        navController.navigate(AnnouncementRoute)
    }

    val navigateMakalah: () -> Unit = {
        navController.navigate(MakalahPdfRoute)
    }

    val navigateInfo: (InfoPageId) -> Unit = { page ->
        navController.navigate(InfoPageRoute(page.id))
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = isHome,
        drawerContent = {
            SekbudDrawerContent(
                onClose = { scope.launch { drawerState.close() } },
                onNavigateHome = navigateHome,
                onNavigateAnnouncement = navigateAnnouncement,
                onNavigateCategory = navigateCategory,
                onNavigateMakalah = navigateMakalah,
                onNavigateInfo = navigateInfo
            )
        }
    ) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = CreamBackground,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            topBar = {
                SekbudTopBar(
                    showBackButton = !isHome,
                    onMenuClick = { scope.launch { drawerState.open() } },
                    onBackClick = { navController.popBackStack() },
                    onBrandClick = navigateHome,
                    onSearchClick = {
                        if (currentRoute != SearchRoute::class.qualifiedName) {
                            navController.navigate(SearchRoute)
                        }
                    }
                )
            }
        ) { innerPadding ->
            NavHost(
                navController = navController,
                startDestination = HomeRoute,
                modifier = Modifier.padding(innerPadding)
            ) {
                composable<HomeRoute> {
                    HomeScreen(
                        uiState = uiState,
                        onNavigateCategory = navigateCategory,
                        onNavigateAnnouncement = navigateAnnouncement,
                        onNavigateMakalah = navigateMakalah,
                        onNavigateInfo = navigateInfo,
                        onOpenUrl = openUrl
                    )
                }

                composable<CategoryListRoute> { backStackEntry ->
                    val args = backStackEntry.toRoute<CategoryListRoute>()
                    val section = SectionCategory.fromKey(args.sectionKey)
                    val items = viewModel.getPublicationsBySection(section)
                    CategoryListScreen(
                        section = section,
                        items = items,
                        onSelectArticle = { articleId ->
                            navController.navigate(ArticleDetailRoute(articleId))
                        },
                        onNavigateHome = navigateHome,
                        onNavigateCategory = navigateCategory,
                        onNavigateAnnouncement = navigateAnnouncement,
                        onNavigateInfo = navigateInfo,
                        onOpenUrl = openUrl
                    )
                }

                composable<ArticleDetailRoute> { backStackEntry ->
                    val args = backStackEntry.toRoute<ArticleDetailRoute>()
                    val publication = viewModel.getPublicationById(args.articleId)
                    ArticleDetailScreen(
                        publication = publication,
                        onNavigateCategory = navigateCategory,
                        onNavigateAnnouncement = navigateAnnouncement,
                        onNavigateInfo = navigateInfo,
                        onOpenUrl = openUrl
                    )
                }

                composable<AnnouncementRoute> {
                    val announcement = uiState.announcement
                    if (announcement != null) {
                        AnnouncementScreen(
                            announcement = announcement,
                            onCopyFeedback = showMessage,
                            onOpenUrl = openUrl,
                            onNavigateCategory = navigateCategory,
                            onNavigateAnnouncement = navigateAnnouncement,
                            onNavigateInfo = navigateInfo
                        )
                    }
                }

                composable<MakalahPdfRoute> {
                    MakalahPdfScreen()
                }

                composable<InfoPageRoute> { backStackEntry ->
                    val args = backStackEntry.toRoute<InfoPageRoute>()
                    val pageId = InfoPageId.fromId(args.pageId)
                    InfoPageScreen(
                        content = viewModel.getInfoPage(pageId),
                        onOpenUrl = openUrl,
                        onNavigateCategory = navigateCategory,
                        onNavigateAnnouncement = navigateAnnouncement,
                        onNavigateInfo = navigateInfo
                    )
                }

                composable<SearchRoute> {
                    SearchScreen(
                        uiState = uiState,
                        onQueryChange = viewModel::updateSearchQuery,
                        onFilterChange = viewModel::updateSearchFilter,
                        onSelectArticle = { articleId ->
                            navController.navigate(ArticleDetailRoute(articleId))
                        },
                        onOpenMakalah = navigateMakalah
                    )
                }
            }
        }
    }
}
