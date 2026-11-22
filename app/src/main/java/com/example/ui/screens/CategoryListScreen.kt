package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.HourglassEmpty
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.model.InfoPageId
import com.example.model.PublicationItem
import com.example.model.SectionCategory
import com.example.ui.components.EditorialCard
import com.example.ui.components.SekbudFooter
import com.example.ui.theme.BrandRed
import com.example.ui.theme.CardSurface
import com.example.ui.theme.InkHeading
import com.example.ui.theme.MutedSepia
import com.example.ui.theme.PlayfairDisplayFontFamily
import com.example.ui.theme.PlusJakartaSansFontFamily
import com.example.ui.theme.WarmBorder

@Composable
fun CategoryListScreen(
    section: SectionCategory,
    items: List<PublicationItem>,
    onSelectArticle: (String) -> Unit,
    onNavigateHome: () -> Unit,
    onNavigateCategory: (SectionCategory) -> Unit,
    onNavigateAnnouncement: () -> Unit,
    onNavigateInfo: (InfoPageId) -> Unit,
    onOpenUrl: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("category_screen_${section.key}"),
        contentPadding = PaddingValues(top = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .widthIn(max = 820.dp)
            ) {
                Text(
                    text = "${section.groupName.uppercase()} • ${section.title.uppercase()}",
                    style = MaterialTheme.typography.labelSmall,
                    color = BrandRed
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = section.title,
                    style = MaterialTheme.typography.headlineMedium,
                    fontFamily = PlayfairDisplayFontFamily,
                    color = InkHeading
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = section.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedSepia
                )
            }
        }

        if (items.isEmpty()) {
            item {
                Surface(
                    color = CardSurface,
                    shape = RoundedCornerShape(4.dp),
                    border = BorderStroke(1.dp, WarmBorder),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .widthIn(max = 820.dp)
                        .testTag("empty_category_card")
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = if (section.isComingSoon) {
                                Icons.Outlined.HourglassEmpty
                            } else {
                                Icons.Outlined.AutoStories
                            },
                            contentDescription = null,
                            tint = BrandRed,
                            modifier = Modifier.size(44.dp)
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = if (section.isComingSoon) {
                                stringResource(R.string.coming_soon_title)
                            } else {
                                stringResource(R.string.empty_archive_title)
                            },
                            style = MaterialTheme.typography.headlineSmall,
                            fontFamily = PlayfairDisplayFontFamily,
                            color = InkHeading,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (section.isComingSoon) {
                                "Materi kajian ${section.title} sedang disiapkan oleh tim redaksi Sekolah Kajian Budaya. Nantikan publikasi berikutnya."
                            } else {
                                "Belum ada dokumen atau tulisan yang diarsipkan pada kategori ${section.title}. Anda dapat mengirimkan karya atau kembali ke beranda."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MutedSepia,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(18.dp))
                        Button(
                            onClick = onNavigateHome,
                            colors = ButtonDefaults.buttonColors(containerColor = BrandRed),
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                text = "Kembali ke Beranda",
                                fontFamily = PlusJakartaSansFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        OutlinedButton(
                            onClick = { onNavigateInfo(InfoPageId.SUBMIT) },
                            border = BorderStroke(1.dp, BrandRed),
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                text = "Kirim Karya ke Redaksi",
                                color = BrandRed,
                                fontFamily = PlusJakartaSansFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }
        } else {
            items(items, key = { it.id }) { pub ->
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    EditorialCard(
                        badge = pub.badgeLabel,
                        title = pub.title,
                        meta = "${pub.authors} • ${pub.date}",
                        snippet = pub.snippet,
                        ctaLabel = stringResource(R.string.read_more),
                        testTag = "publication_card_${pub.id}",
                        onClick = { onSelectArticle(pub.id) }
                    )
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(12.dp))
            SekbudFooter(
                onNavigateCategory = onNavigateCategory,
                onNavigateAnnouncement = onNavigateAnnouncement,
                onNavigateInfo = onNavigateInfo,
                onOpenUrl = onOpenUrl
            )
        }
    }
}
