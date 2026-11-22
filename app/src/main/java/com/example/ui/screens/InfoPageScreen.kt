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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.InfoPageContent
import com.example.model.InfoPageId
import com.example.model.SectionCategory
import com.example.ui.components.SekbudFooter
import com.example.ui.theme.BodyInk
import com.example.ui.theme.BrandRed
import com.example.ui.theme.CardSurface
import com.example.ui.theme.InkHeading
import com.example.ui.theme.MutedSepia
import com.example.ui.theme.PlayfairDisplayFontFamily
import com.example.ui.theme.PlusJakartaSansFontFamily
import com.example.ui.theme.WarmBorder

@Composable
fun InfoPageScreen(
    content: InfoPageContent,
    onOpenUrl: (String) -> Unit,
    onNavigateCategory: (SectionCategory) -> Unit,
    onNavigateAnnouncement: () -> Unit,
    onNavigateInfo: (InfoPageId) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("info_screen_${content.id.id}"),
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
                Column(modifier = Modifier.padding(24.dp)) {
                    Text(
                        text = content.badge,
                        style = MaterialTheme.typography.labelSmall,
                        color = BrandRed
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = content.title,
                        style = MaterialTheme.typography.headlineMedium,
                        fontFamily = PlayfairDisplayFontFamily,
                        color = InkHeading
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = content.intro,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MutedSepia
                    )
                    Spacer(modifier = Modifier.height(18.dp))
                    HorizontalDivider(color = BrandRed, thickness = 2.dp)
                    Spacer(modifier = Modifier.height(18.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(20.dp)) {
                        content.sections.forEach { section ->
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    text = section.heading,
                                    fontFamily = PlayfairDisplayFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    color = InkHeading
                                )
                                section.paragraphs.forEach { para ->
                                    Text(
                                        text = para,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = BodyInk
                                    )
                                }
                                section.links.forEach { action ->
                                    Button(
                                        onClick = { onOpenUrl(action.url) },
                                        colors = ButtonDefaults.buttonColors(containerColor = BrandRed),
                                        shape = RoundedCornerShape(4.dp),
                                        modifier = Modifier.padding(top = 4.dp)
                                    ) {
                                        Text(
                                            text = action.label,
                                            fontFamily = PlusJakartaSansFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 13.sp
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Icon(
                                            imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                                            contentDescription = null,
                                            modifier = Modifier.size(16.dp)
                                        )
                                    }
                                }
                            }
                        }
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
