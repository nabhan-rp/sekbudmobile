package com.example.data

import com.example.model.InfoPageContent
import com.example.model.InfoPageId
import com.example.model.PublicationItem
import com.example.model.RegistrationAnnouncement
import com.example.model.SectionCategory

data class HomeCategoryCard(
    val section: SectionCategory,
    val badge: String,
    val title: String,
    val description: String,
    val ctaText: String,
    val itemCount: Int
)

class SekbudRepository {

    val allPublications: List<PublicationItem> =
        SekbudArticlesData.essays +
            SekbudArticlesData.opinis +
            SekbudArticlesData.cerpens +
            SekbudArticlesData.puisis +
            SekbudArchiveData.bulletins +
            SekbudArchiveData.moduls

    fun getPublicationsBySection(section: SectionCategory): List<PublicationItem> =
        allPublications.filter { it.section == section }

    fun getPublicationById(id: String): PublicationItem? =
        allPublications.find { it.id == id }

    fun getRegistrationAnnouncement(): RegistrationAnnouncement =
        SekbudArchiveData.registrationAnnouncement

    fun getInfoPage(pageId: InfoPageId): InfoPageContent =
        SekbudArchiveData.infoPages.getValue(pageId)

    fun getHomeDirectoryCards(): List<HomeCategoryCard> = listOf(
        HomeCategoryCard(
            section = SectionCategory.PUISI,
            badge = "PUISI",
            title = "Puisi",
            description = "Daftar puisi yang tersedia untuk dibaca.",
            ctaText = "Lihat Daftar Puisi",
            itemCount = getPublicationsBySection(SectionCategory.PUISI).size
        ),
        HomeCategoryCard(
            section = SectionCategory.OPINI,
            badge = "OPINI",
            title = "Opini",
            description = "Koleksi opini dan refleksi dalam kajian budaya.",
            ctaText = "Lihat Daftar Opini",
            itemCount = getPublicationsBySection(SectionCategory.OPINI).size
        ),
        HomeCategoryCard(
            section = SectionCategory.ESSAY,
            badge = "ESSAY",
            title = "Essay",
            description = "Kumpulan essay yang membahas isu budaya dan sosial.",
            ctaText = "Lihat Daftar Essay",
            itemCount = getPublicationsBySection(SectionCategory.ESSAY).size
        ),
        HomeCategoryCard(
            section = SectionCategory.CERPEN,
            badge = "CERPEN",
            title = "Cerpen",
            description = "Cerita pendek reflektif yang menangkap realitas sosial dan pergerakan.",
            ctaText = "Lihat Daftar Cerpen",
            itemCount = getPublicationsBySection(SectionCategory.CERPEN).size
        ),
        HomeCategoryCard(
            section = SectionCategory.MODUL,
            badge = "ARSIP MODUL",
            title = "Modul Kajian",
            description = "Bahan bacaan dasar filsafat, media, dan teori kritis Sekbud.",
            ctaText = "Lihat Daftar Modul",
            itemCount = getPublicationsBySection(SectionCategory.MODUL).size
        ),
        HomeCategoryCard(
            section = SectionCategory.BULLETIN,
            badge = "BULLETIN",
            title = "Bulletin",
            description = "Publikasi ringkas dan tematik dari Sekolah Kajian Budaya.",
            ctaText = "Lihat Bulletin",
            itemCount = getPublicationsBySection(SectionCategory.BULLETIN).size
        ),
        HomeCategoryCard(
            section = SectionCategory.REVIEW_BUKU,
            badge = "REVIEW",
            title = "Review Buku",
            description = "Ulasan buku yang menyegarkan wawasan pembaca.",
            ctaText = "Lihat Daftar Review Buku",
            itemCount = getPublicationsBySection(SectionCategory.REVIEW_BUKU).size
        ),
        HomeCategoryCard(
            section = SectionCategory.BEDAH_BUKU,
            badge = "BEDAH",
            title = "Bedah Buku",
            description = "Pembahasan kritis atas karya buku tertentu.",
            ctaText = "Lihat Bedah Buku",
            itemCount = getPublicationsBySection(SectionCategory.BEDAH_BUKU).size
        ),
        HomeCategoryCard(
            section = SectionCategory.DISKUSI,
            badge = "DISKUSI",
            title = "Diskusi",
            description = "Ruang diskusi dan dokumentasi perbincangan.",
            ctaText = "Lihat Diskusi",
            itemCount = getPublicationsBySection(SectionCategory.DISKUSI).size
        ),
        HomeCategoryCard(
            section = SectionCategory.PODCAST,
            badge = "PODCAST",
            title = "Podcast",
            description = "Rekaman suara dan podcast dari berbagai tema.",
            ctaText = "Lihat Podcast",
            itemCount = getPublicationsBySection(SectionCategory.PODCAST).size
        )
    )

    fun search(query: String, sectionFilter: SectionCategory? = null): List<PublicationItem> {
        val trimmed = query.trim().lowercase()
        val base = if (sectionFilter == null) allPublications else getPublicationsBySection(sectionFilter)
        if (trimmed.isEmpty()) return base
        return base.filter { item ->
            item.title.lowercase().contains(trimmed) ||
                item.badgeLabel.lowercase().contains(trimmed) ||
                item.authors.lowercase().contains(trimmed) ||
                item.snippet.lowercase().contains(trimmed) ||
                item.section.title.lowercase().contains(trimmed) ||
                item.hashtags.any { it.lowercase().contains(trimmed) } ||
                item.paragraphs.any { it.lowercase().contains(trimmed) }
        }
    }
}
