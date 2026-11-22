package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.ZoomIn
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.InfoPageId
import com.example.model.RegistrationAnnouncement
import com.example.model.SectionCategory
import com.example.ui.components.FullscreenImageDialog
import com.example.ui.components.SekbudFooter
import com.example.ui.theme.BodyInk
import com.example.ui.theme.BrandRed
import com.example.ui.theme.CardSurface
import com.example.ui.theme.InkHeading
import com.example.ui.theme.MutedGray
import com.example.ui.theme.MutedSepia
import com.example.ui.theme.PlayfairDisplayFontFamily
import com.example.ui.theme.PlusJakartaSansFontFamily
import com.example.ui.theme.SidebarSurface
import com.example.ui.theme.SubtleBorder
import com.example.ui.theme.WarmBorder

@Composable
fun AnnouncementScreen(
    announcement: RegistrationAnnouncement,
    onCopyFeedback: (String) -> Unit,
    onOpenUrl: (String) -> Unit,
    onNavigateCategory: (SectionCategory) -> Unit,
    onNavigateAnnouncement: () -> Unit,
    onNavigateInfo: (InfoPageId) -> Unit
) {
    val clipboard = LocalClipboardManager.current
    var previewImageRes by remember { mutableStateOf<Int?>(null) }

    if (previewImageRes != null) {
        FullscreenImageDialog(
            imageRes = previewImageRes!!,
            contentDescription = announcement.title,
            onDismiss = { previewImageRes = null }
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("announcement_screen"),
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
                    .widthIn(max = 860.dp)
            ) {
                Column(modifier = Modifier.padding(22.dp)) {
                    Text(
                        text = announcement.badge,
                        style = MaterialTheme.typography.labelSmall,
                        color = BrandRed
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = announcement.title,
                        style = MaterialTheme.typography.headlineMedium,
                        fontFamily = PlayfairDisplayFontFamily,
                        color = InkHeading
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = announcement.themeTitle,
                        fontFamily = PlusJakartaSansFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = BrandRed
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    Row(modifier = Modifier.fillMaxWidth()) {
                        Box(
                            modifier = Modifier
                                .width(4.dp)
                                .height(100.dp)
                                .background(BrandRed)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            announcement.themeParagraphs.forEach { para ->
                                Text(
                                    text = para,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = BodyInk
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    Surface(
                        shape = RoundedCornerShape(4.dp),
                        border = BorderStroke(1.dp, SubtleBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(4.dp))
                            .clickable { previewImageRes = announcement.pamphletImage }
                            .testTag("pamphlet_image_card")
                    ) {
                        Box {
                            Image(
                                painter = painterResource(id = announcement.pamphletImage),
                                contentDescription = "Pamflet Pendaftaran Sekolah Kajian Budaya 2026",
                                contentScale = ContentScale.FillWidth,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Surface(
                                color = InkHeading.copy(alpha = 0.78f),
                                shape = RoundedCornerShape(16.dp),
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(10.dp)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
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
                                        text = "Perbesar Pamflet",
                                        color = CardSurface,
                                        fontFamily = PlusJakartaSansFontFamily,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(22.dp))
                    AnnouncementSectionHeader(
                        icon = Icons.Outlined.CalendarMonth,
                        title = "Timeline Kegiatan"
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        announcement.stages.forEach { stage ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "${stage.phase}:",
                                    fontFamily = PlusJakartaSansFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 14.sp,
                                    color = BodyInk,
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = stage.dateRange,
                                    fontFamily = PlusJakartaSansFontFamily,
                                    fontSize = 14.sp,
                                    color = MutedSepia,
                                    textAlign = TextAlign.End
                                )
                            }
                        }
                    }

                    if (announcement.timelineImages.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(14.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            announcement.timelineImages.forEachIndexed { idx, imgRes ->
                                Image(
                                    painter = painterResource(id = imgRes),
                                    contentDescription = "Poster Timeline ${idx + 1}",
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(150.dp)
                                        .clip(RoundedCornerShape(4.dp))
                                        .border(1.dp, SubtleBorder, RoundedCornerShape(4.dp))
                                        .clickable { previewImageRes = imgRes }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(22.dp))
                    AnnouncementSectionHeader(
                        icon = Icons.Outlined.Payments,
                        title = "Harga Tiket Masuk (HTM)"
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Peserta Internal",
                            fontFamily = PlusJakartaSansFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = BodyInk
                        )
                        Text(
                            text = announcement.htmAmount,
                            fontFamily = PlusJakartaSansFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = BrandRed
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Peserta Eksternal",
                            fontFamily = PlusJakartaSansFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = BodyInk
                        )
                        Text(
                            text = announcement.htmAmount,
                            fontFamily = PlusJakartaSansFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 14.sp,
                            color = BrandRed
                        )
                    }

                    Spacer(modifier = Modifier.height(22.dp))
                    AnnouncementSectionHeader(
                        icon = Icons.Outlined.AccountBalance,
                        title = "Saluran Pembayaran"
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        announcement.paymentMethods.forEachIndexed { idx, method ->
                            Surface(
                                color = SidebarSurface,
                                shape = RoundedCornerShape(4.dp),
                                border = BorderStroke(1.dp, SubtleBorder)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = method.label,
                                            fontFamily = PlusJakartaSansFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 14.sp,
                                            color = BrandRed
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = "${method.accountHolder}: ${method.accountNumber}",
                                            fontFamily = PlusJakartaSansFontFamily,
                                            fontSize = 13.sp,
                                            color = BodyInk
                                        )
                                    }
                                    IconButton(
                                        onClick = {
                                            clipboard.setText(AnnotatedString(method.accountNumber))
                                            onCopyFeedback("${method.label} (${method.accountNumber}) disalin")
                                        },
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .testTag("copy_payment_$idx")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.ContentCopy,
                                            contentDescription = "Salin ${method.label}",
                                            tint = BrandRed
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(22.dp))
                    AnnouncementSectionHeader(
                        icon = Icons.Outlined.Phone,
                        title = "Konfirmasi Pembayaran"
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "Narahubung: ${announcement.contactName}",
                                fontFamily = PlusJakartaSansFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = BodyInk
                            )
                            Text(
                                text = announcement.contactPhone,
                                fontFamily = PlusJakartaSansFontFamily,
                                fontSize = 14.sp,
                                color = MutedGray
                            )
                        }
                        IconButton(
                            onClick = {
                                clipboard.setText(AnnotatedString(announcement.contactPhone))
                                onCopyFeedback("Nomor narahubung disalin")
                            },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("copy_contact_button")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ContentCopy,
                                contentDescription = "Salin nomor narahubung",
                                tint = BrandRed
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = { onOpenUrl(announcement.registrationFormUrl) },
                        colors = ButtonDefaults.buttonColors(containerColor = BrandRed),
                        shape = RoundedCornerShape(4.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(52.dp)
                            .testTag("register_form_button")
                    ) {
                        Text(
                            text = "ISI FORMULIR PENDAFTARAN SEKARANG",
                            fontFamily = PlusJakartaSansFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                    }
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

@Composable
private fun AnnouncementSectionHeader(
    icon: ImageVector,
    title: String
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = BrandRed,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = title,
                fontFamily = PlusJakartaSansFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                color = BrandRed
            )
        }
        Spacer(modifier = Modifier.height(6.dp))
        HorizontalDivider(color = SubtleBorder)
    }
}
