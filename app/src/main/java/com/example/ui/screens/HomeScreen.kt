package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Campaign
import androidx.compose.material.icons.outlined.PictureAsPdf
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.HomeCategoryCard
import com.example.model.InfoPageId
import com.example.model.SectionCategory
import com.example.ui.SekbudUiState
import com.example.ui.components.EditorialCard
import com.example.ui.components.SekbudFooter
import com.example.ui.theme.BodyInk
import com.example.ui.theme.BrandRed
import com.example.ui.theme.BrandRedSoft
import com.example.ui.theme.CardSurface
import com.example.ui.theme.CreamBackground
import com.example.ui.theme.InkHeading
import com.example.ui.theme.MutedGray
import com.example.ui.theme.MutedSepia
import com.example.ui.theme.PlayfairDisplayFontFamily
import com.example.ui.theme.PlusJakartaSansFontFamily
import com.example.ui.theme.WarmBorder

@Composable
fun HomeScreen(
    uiState: SekbudUiState,
    onNavigateCategory: (SectionCategory) -> Unit,
    onNavigateAnnouncement: () -> Unit,
    onNavigateMakalah: () -> Unit,
    onNavigateInfo: (InfoPageId) -> Unit,
    onOpenUrl: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("home_screen"),
        contentPadding = PaddingValues(top = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Surface(
                color = CardSurface,
                shape = RoundedCornerShape(4.dp),
                border = BorderStroke(1.dp, WarmBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .widthIn(max = 820.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.logo_sekbud),
                        contentDescription = stringResource(R.string.logo_desc),
                        modifier = Modifier.size(84.dp),
                        contentScale = ContentScale.Fit
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = stringResource(R.string.brand_header_title),
                        fontFamily = PlayfairDisplayFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp,
                        color = InkHeading,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.brand_tagline),
                        style = MaterialTheme.typography.bodyMedium,
                        fontStyle = FontStyle.Italic,
                        color = MutedSepia,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }

        uiState.announcement?.let { announcement ->
            item {
                Card(
                    onClick = onNavigateAnnouncement,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .widthIn(max = 820.dp)
                        .testTag("home_announcement_card"),
                    shape = RoundedCornerShape(4.dp),
                    colors = CardDefaults.cardColors(containerColor = BrandRedSoft),
                    border = BorderStroke(1.dp, BrandRed.copy(alpha = 0.35f))
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Outlined.Campaign,
                                contentDescription = null,
                                tint = BrandRed,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = announcement.badge,
                                style = MaterialTheme.typography.labelSmall,
                                color = BrandRed
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = announcement.title,
                            style = MaterialTheme.typography.headlineSmall,
                            fontFamily = PlayfairDisplayFontFamily,
                            color = InkHeading
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${announcement.themeTitle} • Pelaksanaan 18–21 Juni 2026",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MutedSepia
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = onNavigateAnnouncement,
                            colors = ButtonDefaults.buttonColors(containerColor = BrandRed),
                            shape = RoundedCornerShape(4.dp),
                            modifier = Modifier.testTag("home_announcement_cta")
                        ) {
                            Text(
                                text = "Lihat Jadwal & Pendaftaran",
                                fontFamily = PlusJakartaSansFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }
        }

        item {
            Card(
                onClick = onNavigateMakalah,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .widthIn(max = 820.dp)
                    .testTag("home_makalah_card"),
                shape = RoundedCornerShape(4.dp),
                colors = CardDefaults.cardColors(containerColor = CardSurface),
                border = BorderStroke(1.dp, WarmBorder)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = BrandRedSoft,
                        shape = RoundedCornerShape(6.dp),
                        modifier = Modifier.size(48.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.PictureAsPdf,
                            contentDescription = "Dokumen PDF Makalah",
                            tint = BrandRed,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "MAKALAH SEKBUD (PDF)",
                            style = MaterialTheme.typography.labelSmall,
                            color = BrandRed
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Stuart Hall and Birmingham School of Cultural Studies",
                            style = MaterialTheme.typography.titleMedium,
                            fontFamily = PlayfairDisplayFontFamily,
                            color = InkHeading
                        )
                    }
                    OutlinedButton(
                        onClick = onNavigateMakalah,
                        border = BorderStroke(1.dp, BrandRed),
                        shape = RoundedCornerShape(4.dp)
                    ) {
                        Text(
                            text = "Baca PDF",
                            color = BrandRed,
                            fontFamily = PlusJakartaSansFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }
            }
        }

        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .widthIn(max = 820.dp)
            ) {
                Text(
                    text = "KATEGORI",
                    style = MaterialTheme.typography.labelSmall,
                    color = BrandRed,
                    fontSize = 12.sp
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Jelajahi berbagai kategori konten Sekolah Kajian Budaya.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MutedSepia
                )
            }
        }

        items(uiState.directoryCards, key = { it.section.key }) { card: HomeCategoryCard ->
            val countMeta = if (card.itemCount > 0) {
                "${card.itemCount} publikasi tersedia"
            } else {
                "Arsip & publikasi berkala"
            }
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                EditorialCard(
                    badge = card.badge,
                    title = card.title,
                    meta = countMeta,
                    snippet = card.description,
                    ctaLabel = card.ctaText,
                    testTag = "category_card_${card.section.key}",
                    onClick = { onNavigateCategory(card.section) }
                )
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
