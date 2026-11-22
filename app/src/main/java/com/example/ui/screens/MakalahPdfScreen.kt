package com.example.ui.screens

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color as AndroidColor
import android.graphics.pdf.PdfRenderer
import android.os.ParcelFileDescriptor
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.BrandRed
import com.example.ui.theme.CardSurface
import com.example.ui.theme.InkHeading
import com.example.ui.theme.MutedGray
import com.example.ui.theme.MutedSepia
import com.example.ui.theme.PlayfairDisplayFontFamily
import com.example.ui.theme.PlusJakartaSansFontFamily
import com.example.ui.theme.WarmBorder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

private const val MAKALAH_ASSET_NAME = "makalah_stuart_hall.pdf"

private sealed interface PdfLoadState {
    data object Loading : PdfLoadState
    data class Loaded(val pages: List<ImageBitmap>) : PdfLoadState
    data class Error(val message: String) : PdfLoadState
}

@Composable
fun MakalahPdfScreen() {
    val context = LocalContext.current
    var pdfState by remember { mutableStateOf<PdfLoadState>(PdfLoadState.Loading) }

    LaunchedEffect(Unit) {
        pdfState = withContext(Dispatchers.IO) {
            renderPdfFromAssets(context, MAKALAH_ASSET_NAME)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .testTag("makalah_pdf_screen")
    ) {
        Surface(
            color = CardSurface,
            border = BorderStroke(1.dp, WarmBorder),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "MAKALAH SEKBUD",
                    style = MaterialTheme.typography.labelSmall,
                    color = BrandRed
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Stuart Hall and Birmingham School of Cultural Studies",
                    style = MaterialTheme.typography.titleLarge,
                    fontFamily = PlayfairDisplayFontFamily,
                    color = InkHeading
                )
            }
        }

        when (val state = pdfState) {
            is PdfLoadState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator(color = BrandRed)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "Memuat dokumen makalah PDF…",
                            fontFamily = PlusJakartaSansFontFamily,
                            color = MutedSepia
                        )
                    }
                }
            }

            is PdfLoadState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = state.message,
                        color = BrandRed,
                        fontFamily = PlusJakartaSansFontFamily
                    )
                }
            }

            is PdfLoadState.Loaded -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .navigationBarsPadding(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    itemsIndexed(state.pages) { index, bitmap ->
                        Surface(
                            color = CardSurface,
                            shape = RoundedCornerShape(4.dp),
                            border = BorderStroke(1.dp, WarmBorder),
                            shadowElevation = 2.dp,
                            modifier = Modifier
                                .fillMaxWidth()
                                .widthIn(max = 860.dp)
                                .testTag("pdf_page_$index")
                        ) {
                            Column {
                                val aspectRatio = bitmap.width.toFloat() / bitmap.height.coerceAtLeast(1)
                                Image(
                                    bitmap = bitmap,
                                    contentDescription = "Makalah halaman ${index + 1}",
                                    contentScale = ContentScale.FillWidth,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .aspectRatio(aspectRatio)
                                )
                                Text(
                                    text = "Halaman ${index + 1} dari ${state.pages.size}",
                                    fontFamily = PlusJakartaSansFontFamily,
                                    fontWeight = FontWeight.Medium,
                                    fontSize = 12.sp,
                                    color = MutedGray,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun renderPdfFromAssets(context: Context, assetName: String): PdfLoadState {
    return try {
        val tempFile = File(context.cacheDir, assetName)
        if (!tempFile.exists()) {
            context.assets.open(assetName).use { input ->
                tempFile.outputStream().use { output ->
                    input.copyTo(output)
                }
            }
        }
        val descriptor = ParcelFileDescriptor.open(tempFile, ParcelFileDescriptor.MODE_READ_ONLY)
        val renderedPages = mutableListOf<ImageBitmap>()
        descriptor.use { pfd ->
            PdfRenderer(pfd).use { renderer ->
                val targetWidth = 1080
                for (i in 0 until renderer.pageCount) {
                    renderer.openPage(i).use { page ->
                        val scale = targetWidth.toFloat() / page.width.coerceAtLeast(1)
                        val height = (page.height * scale).toInt().coerceAtLeast(1)
                        val bitmap = Bitmap.createBitmap(targetWidth, height, Bitmap.Config.ARGB_8888)
                        val canvas = Canvas(bitmap)
                        canvas.drawColor(AndroidColor.WHITE)
                        page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                        renderedPages.add(bitmap.asImageBitmap())
                    }
                }
            }
        }
        PdfLoadState.Loaded(renderedPages)
    } catch (e: Exception) {
        PdfLoadState.Error("Gagal membuka dokumen makalah: ${e.localizedMessage ?: "Kesalahan tidak diketahui"}")
    }
}
