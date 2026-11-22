package com.example.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.ZoomIn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.InfoPageId
import com.example.model.PublicationItem
import com.example.model.SectionCategory
import com.example.ui.components.FullscreenImageDialog
import com.example.ui.components.SekbudFooter
import com.example.ui.theme.BodyInk
import com.example.ui.theme.BrandRed
import com.example.ui.theme.BrandRedSoft
import com.example.ui.theme.CardSurface
import com.example.ui.theme.InkHeading
import com.example.ui.theme.LoraFontFamily
import com.example.ui.theme.MutedGray
import com.example.ui.theme.MutedSepia
import com.example.ui.theme.PlayfairDisplayFontFamily
import com.example.ui.theme.PlusJakartaSansFontFamily
import com.example.ui.theme.SidebarSurface
import com.example.ui.theme.WarmBorder

private val opiniSubheadings = setOf(
    "Sifat: Idealisme Perubahan vs Realisme Pemasukan",
    "Struktur: Senioritas Egaliter vs Hierarki Absolut",
    "Komunikasi: Dialektika Pemikiran vs Instruksi Peraturan",
    "Titik Temu"
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ArticleDetailScreen(
    publication: PublicationItem?,
    onNavigateCategory: (SectionCategory) -> Unit,
    onNavigateAnnouncement: () -> Unit,
    onNavigateInfo: (InfoPageId) -> Unit,
    onOpenUrl: (String) -> Unit
) {
    var previewImageRes by remember { mutableStateOf<Int?>(null) }

    if (previewImageRes != null) {
        FullscreenImageDialog(
            imageRes = previewImageRes!!,
            contentDescription = publication?.title ?: "Pratinjau Gambar",
            onDismiss = { previewImageRes = null }
        )
    }

    if (publication == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "Artikel tidak ditemukan.",
                style = MaterialTheme.typography.titleMedium,
                color = MutedSepia
            )
        }
        return
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("article_detail_screen"),
        contentPadding = PaddingValues(top = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Surface(
                color = CardSurface,
                shape = RoundedCornerShape(4.dp),
                border = BorderStroke(1.dp, WarmBorder),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .widthIn(max = 860.dp)
            ) {
                Column(modifier = Modifier.padding(24.dp)) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = publication.badgeLabel.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = BrandRed,
                            letterSpacing = 1.5.sp
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = publication.title,
                            style = MaterialTheme.typography.headlineMedium,
                            fontFamily = PlayfairDisplayFontFamily,
                            color = InkHeading,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = "Diterbitkan ${publication.date} • ${publication.authors}",
                            fontFamily = PlusJakartaSansFontFamily,
                            fontSize = 13.sp,
                            fontStyle = FontStyle.Italic,
                            color = MutedGray,
                            textAlign = TextAlign.Center
                        )
                    }

                    Spacer(modifier = Modifier.height(18.dp))
                    HorizontalDivider(color = BrandRed, thickness = 2.dp)
                    Spacer(modifier = Modifier.height(22.dp))

                    if (publication.isPoetry) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .width(3.dp)
                                    .height(28.dp)
                                    .background(BrandRed)
                            )
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                                publication.paragraphs.forEach { stanza ->
                                    Text(
                                        text = stanza,
                                        fontFamily = LoraFontFamily,
                                        fontSize = 16.sp,
                                        lineHeight = 28.sp,
                                        color = BodyInk
                                    )
                                }
                            }
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            publication.paragraphs.forEach { paragraph ->
                                if (paragraph in opiniSubheadings) {
                                    Text(
                                        text = paragraph,
                                        fontFamily = PlayfairDisplayFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 18.sp,
                                        lineHeight = 26.sp,
                                        color = InkHeading,
                                        modifier = Modifier.padding(top = 8.dp)
                                    )
                                } else {
                                    Text(
                                        text = paragraph,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = BodyInk
                                    )
                                }
                            }
                        }
                    }

                    if (publication.hashtags.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(20.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            publication.hashtags.forEach { tag ->
                                Surface(
                                    color = BrandRedSoft,
                                    shape = RoundedCornerShape(4.dp)
                                ) {
                                    Text(
                                        text = tag,
                                        color = BrandRed,
                                        fontFamily = PlusJakartaSansFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 12.sp,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                    )
                                }
                            }
                        }
                    }

                    if (!publication.externalDocUrl.isNullOrBlank()) {
                        Spacer(modifier = Modifier.height(24.dp))
                        Button(
                            onClick = { onOpenUrl(publication.externalDocUrl) },
                            colors = ButtonDefaults.buttonColors(containerColor = BrandRed),
                            shape = RoundedCornerShape(4.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("open_external_doc_button")
                        ) {
                            Text(
                                text = publication.externalDocLabel,
                                fontFamily = PlusJakartaSansFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    } else if (publication.hasUnavailableLocalDoc) {
                        Spacer(modifier = Modifier.height(22.dp))
                        Surface(
                            color = SidebarSurface,
                            shape = RoundedCornerShape(4.dp),
                            border = BorderStroke(1.dp, WarmBorder)
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Info,
                                    contentDescription = null,
                                    tint = BrandRed
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = "Tautan berkas lengkap modul ini sebelumnya merujuk ke file lokal penyusun dan belum tersedia secara daring.",
                                    fontFamily = PlusJakartaSansFontFamily,
                                    fontSize = 13.sp,
                                    color = MutedSepia
                                )
                            }
                        }
                    }

                    if (publication.galleryImages.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(26.dp))
                        HorizontalDivider(color = WarmBorder)
                        Spacer(modifier = Modifier.height(18.dp))
                        Text(
                            text = "GALERI LEMBAR BULETIN (KETUK UNTUK PERBESAR)",
                            style = MaterialTheme.typography.labelSmall,
                            color = BrandRed
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        BulletinGalleryGrid(
                            images = publication.galleryImages,
                            title = publication.title,
                            onImageClick = { previewImageRes = it }
                        )
                    }

                    Spacer(modifier = Modifier.height(28.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(SidebarSurface, RoundedCornerShape(2.dp))
                            .border(1.dp, WarmBorder, RoundedCornerShape(2.dp))
                    ) {
                        Box(
                            modifier = Modifier
                                .width(4.dp)
                                .height(68.dp)
                                .background(BrandRed)
                        )
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = if (publication.isPoetry && publication.poemSignature.isNotBlank()) {
                                    publication.poemSignature
                                } else {
                                    "Penulis: ${publication.authors}"
                                },
                                fontFamily = PlusJakartaSansFontFamily,
                                fontWeight = FontWeight.Medium,
                                fontSize = 14.sp,
                                color = BodyInk
                            )
                            if (!publication.isPoetry) {
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "Tanggal Publikasi: ${publication.date}",
                                    fontFamily = PlusJakartaSansFontFamily,
                                    fontSize = 12.sp,
                                    color = MutedGray
                                )
                            }
                        }
                    }
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(24.dp))
            SekbudFooter(
                onNavigateCategory = onNavigateCategory,
                onNavigateAnnouncement = onNavigateAnnouncement,
                onNavigateInfo = onNavigateInfo,
                onOpenUrl = onOpenUrl
            )
        }
    }
}

@Composable
private fun BulletinGalleryGrid(
    @DrawableRes images: List<Int>,
    title: String,
    onImageClick: (Int) -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        images.forEachIndexed { index, resId ->
            Surface(
                shape = RoundedCornerShape(4.dp),
                border = BorderStroke(1.dp, WarmBorder),
                shadowElevation = 2.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(4.dp))
                    .clickable { onImageClick(resId) }
                    .testTag("bulletin_image_$index")
            ) {
                Box {
                    Image(
                        painter = painterResource(id = resId),
                        contentDescription = "$title halaman ${index + 1}",
                        contentScale = ContentScale.FillWidth,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Surface(
                        color = InkHeading.copy(alpha = 0.72f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ZoomIn,
                                contentDescription = null,
                                tint = CardSurface,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Hal. ${index + 1}",
                                color = CardSurface,
                                fontFamily = PlusJakartaSansFontFamily,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}
