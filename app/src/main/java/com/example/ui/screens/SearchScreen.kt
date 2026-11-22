package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.SectionCategory
import com.example.ui.SekbudUiState
import com.example.ui.components.EditorialCard
import com.example.ui.theme.BodyInk
import com.example.ui.theme.BrandRed
import com.example.ui.theme.BrandRedSoft
import com.example.ui.theme.CardSurface
import com.example.ui.theme.InkHeading
import com.example.ui.theme.MutedGray
import com.example.ui.theme.MutedSepia
import com.example.ui.theme.PlayfairDisplayFontFamily
import com.example.ui.theme.PlusJakartaSansFontFamily
import com.example.ui.theme.WarmBorder

private val searchableSections = listOf(
    SectionCategory.ESSAY,
    SectionCategory.OPINI,
    SectionCategory.CERPEN,
    SectionCategory.PUISI,
    SectionCategory.BULLETIN,
    SectionCategory.MODUL
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SearchScreen(
    uiState: SekbudUiState,
    onQueryChange: (String) -> Unit,
    onFilterChange: (SectionCategory?) -> Unit,
    onSelectArticle: (String) -> Unit,
    onOpenMakalah: () -> Unit
) {
    val showMakalahShortcut = uiState.selectedSearchFilter == null && (
        uiState.searchQuery.isBlank() ||
            "makalah stuart hall birmingham cultural studies".contains(uiState.searchQuery.trim().lowercase())
        )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding()
            .testTag("search_screen"),
        contentPadding = PaddingValues(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 820.dp)
            ) {
                Text(
                    text = "PENCARIAN KONTEN",
                    style = MaterialTheme.typography.labelSmall,
                    color = BrandRed
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = uiState.searchQuery,
                    onValueChange = onQueryChange,
                    placeholder = {
                        Text(
                            text = stringResource(R.string.search_hint),
                            fontFamily = PlusJakartaSansFontFamily,
                            fontSize = 14.sp
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Filled.Search,
                            contentDescription = null,
                            tint = BrandRed
                        )
                    },
                    trailingIcon = {
                        if (uiState.searchQuery.isNotEmpty()) {
                            IconButton(
                                onClick = { onQueryChange("") },
                                modifier = Modifier.testTag("search_clear_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Filled.Clear,
                                    contentDescription = "Hapus pencarian",
                                    tint = MutedGray
                                )
                            }
                        }
                    },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = CardSurface,
                        unfocusedContainerColor = CardSurface,
                        focusedBorderColor = BrandRed,
                        unfocusedBorderColor = WarmBorder,
                        focusedTextColor = BodyInk,
                        unfocusedTextColor = BodyInk
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("search_input")
                )

                Spacer(modifier = Modifier.height(10.dp))

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    FilterChip(
                        selected = uiState.selectedSearchFilter == null,
                        onClick = { onFilterChange(null) },
                        label = { Text("Semua", fontFamily = PlusJakartaSansFontFamily) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BrandRedSoft,
                            selectedLabelColor = BrandRed
                        )
                    )
                    searchableSections.forEach { section ->
                        FilterChip(
                            selected = uiState.selectedSearchFilter == section,
                            onClick = {
                                onFilterChange(
                                    if (uiState.selectedSearchFilter == section) null else section
                                )
                            },
                            label = { Text(section.title, fontFamily = PlusJakartaSansFontFamily) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = BrandRedSoft,
                                selectedLabelColor = BrandRed
                            )
                        )
                    }
                }
            }
        }

        if (showMakalahShortcut) {
            item {
                EditorialCard(
                    badge = "MAKALAH PDF",
                    title = "Stuart Hall and Birmingham School of Cultural Studies",
                    meta = "Dokumen PDF Terbundel",
                    snippet = "Makalah kajian teori Cultural Studies oleh Stuart Hall dan Mazhab Birmingham.",
                    ctaLabel = "Buka Makalah PDF",
                    testTag = "search_makalah_card",
                    onClick = onOpenMakalah
                )
            }
        }

        if (uiState.searchResults.isEmpty() && !showMakalahShortcut) {
            item {
                Surface(
                    color = CardSurface,
                    shape = RoundedCornerShape(4.dp),
                    border = BorderStroke(1.dp, WarmBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .widthIn(max = 820.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.SearchOff,
                            contentDescription = null,
                            tint = BrandRed
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "Tidak ditemukan hasil untuk \"${uiState.searchQuery}\"",
                            fontFamily = PlayfairDisplayFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp,
                            color = InkHeading
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Coba kata kunci lain seperti Stuart Hall, Baudrillard, puisi, buletin, atau Marx.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MutedSepia
                        )
                    }
                }
            }
        } else {
            items(uiState.searchResults, key = { it.id }) { pub ->
                EditorialCard(
                    badge = "${pub.section.title.uppercase()} • ${pub.badgeLabel}",
                    title = pub.title,
                    meta = "${pub.authors} • ${pub.date}",
                    snippet = pub.snippet,
                    ctaLabel = stringResource(R.string.read_more),
                    testTag = "search_result_${pub.id}",
                    onClick = { onSelectArticle(pub.id) }
                )
            }
        }
    }
}
