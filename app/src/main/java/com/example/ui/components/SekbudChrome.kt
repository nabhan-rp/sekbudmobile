package com.example.ui.components

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.model.InfoPageId
import com.example.model.SectionCategory
import com.example.ui.theme.BodyInk
import com.example.ui.theme.BrandRed
import com.example.ui.theme.CardSurface
import com.example.ui.theme.FooterCharcoal
import com.example.ui.theme.FooterTextLight
import com.example.ui.theme.FooterTextMuted
import com.example.ui.theme.InkHeading
import com.example.ui.theme.MutedGray
import com.example.ui.theme.MutedSepia
import com.example.ui.theme.PlayfairDisplayFontFamily
import com.example.ui.theme.PlusJakartaSansFontFamily
import com.example.ui.theme.SidebarSurface
import com.example.ui.theme.SubtleBorder
import com.example.ui.theme.WarmBorder

fun openExternalUrl(
    context: Context,
    url: String,
    onError: (String) -> Unit
) {
    try {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        context.startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        onError("Tidak ditemukan aplikasi untuk membuka tautan ini.")
    } catch (_: Exception) {
        onError("Gagal membuka tautan eksternal.")
    }
}

@Composable
fun SekbudTopBar(
    showBackButton: Boolean,
    onMenuClick: () -> Unit,
    onBackClick: () -> Unit,
    onBrandClick: () -> Unit,
    onSearchClick: () -> Unit
) {
    Surface(
        color = CardSurface,
        shadowElevation = 2.dp
    ) {
        Column(modifier = Modifier.windowInsetsPadding(WindowInsets.statusBars)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (showBackButton) {
                    IconButton(
                        onClick = onBackClick,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .border(1.5.dp, BodyInk, RoundedCornerShape(4.dp))
                            .size(42.dp)
                            .testTag("back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.back_desc),
                            tint = BodyInk
                        )
                    }
                } else {
                    IconButton(
                        onClick = onMenuClick,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .border(1.5.dp, BodyInk, RoundedCornerShape(4.dp))
                            .size(42.dp)
                            .testTag("drawer_menu_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Menu,
                            contentDescription = stringResource(R.string.nav_menu_desc),
                            tint = BodyInk
                        )
                    }
                }

                Row(
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 8.dp)
                        .clip(RoundedCornerShape(6.dp))
                        .clickable(onClick = onBrandClick)
                        .padding(vertical = 4.dp)
                        .testTag("brand_header"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.logo_sekbud),
                        contentDescription = stringResource(R.string.logo_desc),
                        modifier = Modifier.size(38.dp),
                        contentScale = ContentScale.Fit
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = buildAnnotatedString {
                            withStyle(SpanStyle(color = BrandRed, fontWeight = FontWeight.Bold)) {
                                append("SEKOLAH ")
                            }
                            withStyle(SpanStyle(color = BodyInk, fontWeight = FontWeight.Bold)) {
                                append("KAJIAN BUDAYA")
                            }
                        },
                        fontFamily = PlusJakartaSansFontFamily,
                        fontSize = 15.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                IconButton(
                    onClick = onSearchClick,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .border(1.5.dp, BodyInk, RoundedCornerShape(4.dp))
                        .size(42.dp)
                        .testTag("search_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = stringResource(R.string.nav_search_desc),
                        tint = BodyInk
                    )
                }
            }
            HorizontalDivider(color = SubtleBorder, thickness = 1.dp)
        }
    }
}

@Composable
fun SekbudDrawerContent(
    onClose: () -> Unit,
    onNavigateHome: () -> Unit,
    onNavigateAnnouncement: () -> Unit,
    onNavigateCategory: (SectionCategory) -> Unit,
    onNavigateMakalah: () -> Unit,
    onNavigateInfo: (InfoPageId) -> Unit
) {
    var kajianOpen by remember { mutableStateOf(false) }
    var tulisanOpen by remember { mutableStateOf(true) }
    var arsipOpen by remember { mutableStateOf(false) }
    var lainnyaOpen by remember { mutableStateOf(false) }

    ModalDrawerSheet(
        drawerContainerColor = SidebarSurface,
        modifier = Modifier.width(280.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Image(
                        painter = painterResource(id = R.drawable.logo_sekbud),
                        contentDescription = stringResource(R.string.logo_desc),
                        modifier = Modifier.size(34.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "SEKBUD",
                        fontFamily = PlusJakartaSansFontFamily,
                        fontWeight = FontWeight.Bold,
                        color = BrandRed,
                        fontSize = 16.sp
                    )
                }
                IconButton(
                    onClick = onClose,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .border(1.5.dp, BodyInk, RoundedCornerShape(4.dp))
                        .size(40.dp)
                        .testTag("drawer_close_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = stringResource(R.string.nav_close_desc),
                        tint = BodyInk
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = SubtleBorder)
            Spacer(modifier = Modifier.height(12.dp))

            DrawerMainItem(
                label = "Home",
                testTag = "drawer_home",
                onClick = {
                    onClose()
                    onNavigateHome()
                }
            )
            DrawerMainItem(
                label = "Pengumuman",
                testTag = "drawer_pengumuman",
                onClick = {
                    onClose()
                    onNavigateAnnouncement()
                }
            )

            DrawerExpandableGroup(
                title = "Kajian",
                expanded = kajianOpen,
                onToggle = { kajianOpen = !kajianOpen },
                items = listOf(
                    "Pendidikan" to { onNavigateCategory(SectionCategory.KAJIAN_PENDIDIKAN) },
                    "Politik" to { onNavigateCategory(SectionCategory.KAJIAN_POLITIK) },
                    "Teknologi" to { onNavigateCategory(SectionCategory.KAJIAN_TEKNOLOGI) },
                    "Kultur" to { onNavigateCategory(SectionCategory.KAJIAN_KULTUR) }
                ),
                onClose = onClose
            )

            DrawerExpandableGroup(
                title = "Tulisan",
                expanded = tulisanOpen,
                onToggle = { tulisanOpen = !tulisanOpen },
                items = listOf(
                    "Essay" to { onNavigateCategory(SectionCategory.ESSAY) },
                    "Opini" to { onNavigateCategory(SectionCategory.OPINI) },
                    "Cerpen" to { onNavigateCategory(SectionCategory.CERPEN) },
                    "Puisi" to { onNavigateCategory(SectionCategory.PUISI) },
                    "Review Buku" to { onNavigateCategory(SectionCategory.REVIEW_BUKU) },
                    "Makalah (PDF)" to { onNavigateMakalah() }
                ),
                onClose = onClose
            )

            DrawerExpandableGroup(
                title = "Arsip",
                expanded = arsipOpen,
                onToggle = { arsipOpen = !arsipOpen },
                items = listOf(
                    "Modul" to { onNavigateCategory(SectionCategory.MODUL) },
                    "TOR" to { onNavigateCategory(SectionCategory.TOR) },
                    "Foto" to { onNavigateCategory(SectionCategory.FOTO) },
                    "Video" to { onNavigateCategory(SectionCategory.VIDEO) },
                    "Bulletin" to { onNavigateCategory(SectionCategory.BULLETIN) }
                ),
                onClose = onClose
            )

            DrawerExpandableGroup(
                title = "Lainnya",
                expanded = lainnyaOpen,
                onToggle = { lainnyaOpen = !lainnyaOpen },
                items = listOf(
                    "Podcast" to { onNavigateCategory(SectionCategory.PODCAST) },
                    "Bedah Buku" to { onNavigateCategory(SectionCategory.BEDAH_BUKU) },
                    "Diskusi" to { onNavigateCategory(SectionCategory.DISKUSI) }
                ),
                onClose = onClose
            )

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = SubtleBorder)
            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "INFORMASI & REDAKSI",
                style = MaterialTheme.typography.labelSmall,
                color = MutedGray,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            listOf(
                InfoPageId.ABOUT,
                InfoPageId.SUBMIT,
                InfoPageId.KERJASAMA,
                InfoPageId.CONTACT,
                InfoPageId.DONATE,
                InfoPageId.TOS,
                InfoPageId.PRIVACY
            ).forEach { page ->
                DrawerSubItem(
                    label = page.title,
                    onClick = {
                        onClose()
                        onNavigateInfo(page)
                    }
                )
            }
            Spacer(modifier = Modifier.navigationBarsPadding())
        }
    }
}

@Composable
private fun DrawerMainItem(
    label: String,
    testTag: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(4.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp, horizontal = 4.dp)
            .testTag(testTag)
    ) {
        Text(
            text = label,
            fontFamily = PlusJakartaSansFontFamily,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = BrandRed
        )
    }
}

@Composable
private fun DrawerExpandableGroup(
    title: String,
    expanded: Boolean,
    onToggle: () -> Unit,
    items: List<Pair<String, () -> Unit>>,
    onClose: () -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .minimumInteractiveComponentSize()
                .clip(RoundedCornerShape(4.dp))
                .clickable(onClick = onToggle)
                .padding(vertical = 10.dp, horizontal = 4.dp)
                .testTag("drawer_group_${title.lowercase()}"),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = title,
                fontFamily = PlusJakartaSansFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = BrandRed
            )
            Icon(
                imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                contentDescription = if (expanded) "Tutup $title" else "Buka $title",
                tint = BrandRed
            )
        }
        AnimatedVisibility(visible = expanded) {
            Column(modifier = Modifier.padding(start = 16.dp, bottom = 6.dp)) {
                items.forEach { (label, action) ->
                    DrawerSubItem(
                        label = label,
                        onClick = {
                            onClose()
                            action()
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun DrawerSubItem(
    label: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .minimumInteractiveComponentSize()
            .clip(RoundedCornerShape(4.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp, horizontal = 4.dp)
    ) {
        Text(
            text = label,
            fontFamily = PlusJakartaSansFontFamily,
            fontWeight = FontWeight.Medium,
            fontSize = 15.sp,
            color = BodyInk
        )
    }
}

@Composable
fun EditorialCard(
    badge: String,
    title: String,
    meta: String? = null,
    snippet: String,
    ctaLabel: String,
    testTag: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .widthIn(max = 820.dp)
            .testTag(testTag),
        shape = RoundedCornerShape(4.dp),
        colors = CardDefaults.cardColors(containerColor = CardSurface),
        border = BorderStroke(1.dp, WarmBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = badge.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = BrandRed
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                fontFamily = PlayfairDisplayFontFamily,
                color = InkHeading
            )
            if (!meta.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = meta,
                    fontFamily = PlusJakartaSansFontFamily,
                    fontSize = 12.sp,
                    color = MutedGray
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = snippet,
                style = MaterialTheme.typography.bodyMedium,
                color = MutedSepia
            )
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "$ctaLabel »",
                fontFamily = PlusJakartaSansFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                letterSpacing = 0.5.sp,
                color = BrandRed,
                textDecoration = TextDecoration.Underline
            )
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SekbudFooter(
    onNavigateCategory: (SectionCategory) -> Unit,
    onNavigateAnnouncement: () -> Unit,
    onNavigateInfo: (InfoPageId) -> Unit,
    onOpenUrl: (String) -> Unit
) {
    Surface(
        color = FooterCharcoal,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 32.dp)
                .navigationBarsPadding()
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = R.drawable.logo_sekbud),
                    contentDescription = stringResource(R.string.logo_desc),
                    modifier = Modifier.size(44.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = buildAnnotatedString {
                        withStyle(SpanStyle(color = BrandRed, fontWeight = FontWeight.Bold)) {
                            append("SEKOLAH ")
                        }
                        withStyle(SpanStyle(color = Color.White, fontWeight = FontWeight.Bold)) {
                            append("KAJIAN BUDAYA")
                        }
                    },
                    fontFamily = PlayfairDisplayFontFamily,
                    fontSize = 20.sp
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(
                    InfoPageId.ABOUT,
                    InfoPageId.TOS,
                    InfoPageId.CONTACT,
                    InfoPageId.PRIVACY
                ).forEach { page ->
                    Text(
                        text = page.title,
                        color = FooterTextLight,
                        fontFamily = PlusJakartaSansFontFamily,
                        fontSize = 14.sp,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clickable { onNavigateInfo(page) }
                            .padding(vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = Color(0xFF555555))
            Spacer(modifier = Modifier.height(16.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(24.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                FooterColumn(
                    title = "Kajian",
                    links = listOf(
                        "Pendidikan" to { onNavigateCategory(SectionCategory.KAJIAN_PENDIDIKAN) },
                        "Politik" to { onNavigateCategory(SectionCategory.KAJIAN_POLITIK) },
                        "Teknologi" to { onNavigateCategory(SectionCategory.KAJIAN_TEKNOLOGI) },
                        "Kultur" to { onNavigateCategory(SectionCategory.KAJIAN_KULTUR) }
                    )
                )
                FooterColumn(
                    title = "Tulisan",
                    links = listOf(
                        "1. Essay" to { onNavigateCategory(SectionCategory.ESSAY) },
                        "2. Opini" to { onNavigateCategory(SectionCategory.OPINI) },
                        "3. Cerpen" to { onNavigateCategory(SectionCategory.CERPEN) },
                        "4. Puisi" to { onNavigateCategory(SectionCategory.PUISI) },
                        "5. Review Buku" to { onNavigateCategory(SectionCategory.REVIEW_BUKU) }
                    )
                )
                FooterColumn(
                    title = "Arsip",
                    links = listOf(
                        "1. Modul" to { onNavigateCategory(SectionCategory.MODUL) },
                        "2. TOR" to { onNavigateCategory(SectionCategory.TOR) },
                        "3. Foto" to { onNavigateCategory(SectionCategory.FOTO) },
                        "4. Video" to { onNavigateCategory(SectionCategory.VIDEO) },
                        "5. Bulletin" to { onNavigateCategory(SectionCategory.BULLETIN) }
                    )
                )
                FooterColumn(
                    title = "Lainnya",
                    links = listOf(
                        "Pengumuman" to onNavigateAnnouncement,
                        "1. Podcast" to { onNavigateCategory(SectionCategory.PODCAST) },
                        "2. Bedah Buku" to { onNavigateCategory(SectionCategory.BEDAH_BUKU) },
                        "3. Diskusi" to { onNavigateCategory(SectionCategory.DISKUSI) }
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))
            HorizontalDivider(color = Color(0xFF555555))
            Spacer(modifier = Modifier.height(16.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                TextButton(
                    onClick = { onNavigateInfo(InfoPageId.KERJASAMA) },
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text("Kerjasama & Portofolio", color = FooterTextLight, fontSize = 13.sp)
                }
                TextButton(
                    onClick = { onNavigateInfo(InfoPageId.SUBMIT) },
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text("Undangan Menulis", color = FooterTextLight, fontSize = 13.sp)
                }
                TextButton(
                    onClick = { onNavigateInfo(InfoPageId.DONATE) },
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text("Premium", color = FooterTextLight, fontSize = 13.sp)
                }
                TextButton(
                    onClick = { onOpenUrl("https://www.youtube.com/@pmiiadhumchanel5809") },
                    contentPadding = PaddingValues(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text("YouTube", color = FooterTextLight, fontSize = 13.sp)
                }
                TextButton(
                    onClick = { onOpenUrl("https://instagram.com/pmiiadhum") },
                    colors = ButtonDefaults.textButtonColors(
                        containerColor = Color.White,
                        contentColor = BodyInk
                    ),
                    shape = RoundedCornerShape(20.dp),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 6.dp)
                ) {
                    Text(
                        "PMII ADHUM",
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp,
                        fontFamily = PlusJakartaSansFontFamily
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "© 2026, Sekolah Kajian Budaya (PMII ADHUM).",
                color = Color(0xFF9E9E9E),
                fontSize = 12.sp,
                fontFamily = PlusJakartaSansFontFamily
            )
        }
    }
}

@Composable
private fun FooterColumn(
    title: String,
    links: List<Pair<String, () -> Unit>>
) {
    Column(modifier = Modifier.widthIn(min = 120.dp)) {
        Text(
            text = title,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp,
            fontFamily = PlusJakartaSansFontFamily
        )
        Spacer(modifier = Modifier.height(8.dp))
        links.forEach { (label, onClick) ->
            Text(
                text = label,
                color = FooterTextMuted,
                fontSize = 13.sp,
                fontFamily = PlusJakartaSansFontFamily,
                modifier = Modifier
                    .clickable(onClick = onClick)
                    .padding(vertical = 4.dp)
            )
        }
    }
}

@Composable
fun FullscreenImageDialog(
    @DrawableRes imageRes: Int,
    contentDescription: String,
    onDismiss: () -> Unit
) {
    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset.Zero) }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.92f))
                .pointerInput(Unit) {
                    detectTransformGestures { _, pan, zoom, _ ->
                        val nextScale = (scale * zoom).coerceIn(1f, 4f)
                        scale = nextScale
                        offset = if (nextScale > 1f) offset + pan else Offset.Zero
                    }
                }
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = contentDescription,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
                    .graphicsLayer(
                        scaleX = scale,
                        scaleY = scale,
                        translationX = offset.x,
                        translationY = offset.y
                    )
            )
            IconButton(
                onClick = onDismiss,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .windowInsetsPadding(WindowInsets.statusBars)
                    .padding(16.dp)
                    .minimumInteractiveComponentSize()
                    .background(Color.Black.copy(alpha = 0.6f), RoundedCornerShape(24.dp))
            ) {
                Icon(
                    imageVector = Icons.Filled.Close,
                    contentDescription = "Tutup pratinjau gambar",
                    tint = Color.White
                )
            }
        }
    }
}
