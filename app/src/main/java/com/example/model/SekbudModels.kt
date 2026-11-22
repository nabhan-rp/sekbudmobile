package com.example.model

import androidx.annotation.DrawableRes

enum class SectionCategory(
    val key: String,
    val title: String,
    val groupName: String,
    val description: String,
    val isComingSoon: Boolean = false
) {
    ESSAY(
        key = "essay",
        title = "Essay",
        groupName = "Tulisan",
        description = "Ulasan kritis, analisis budaya, media, dan dinamika sosial."
    ),
    OPINI(
        key = "opini",
        title = "Opini",
        groupName = "Tulisan",
        description = "Pandangan tajam seputar isu sosial, pergerakan, dan kemanusiaan."
    ),
    CERPEN(
        key = "cerpen",
        title = "Cerpen",
        groupName = "Tulisan",
        description = "Cerita pendek reflektif yang menangkap realitas mahasiswa dan pergerakan."
    ),
    PUISI(
        key = "puisi",
        title = "Puisi",
        groupName = "Tulisan",
        description = "Kumpulan sajak dan karya sastra dari penulis-penulis muda."
    ),
    REVIEW_BUKU(
        key = "review_buku",
        title = "Review Buku",
        groupName = "Tulisan",
        description = "Ulasan mendalam terhadap buku-buku filsafat, sejarah, dan sastra."
    ),
    BULLETIN(
        key = "bulletin",
        title = "Bulletin",
        groupName = "Lainnya",
        description = "Informasi berkala seputar literasi digital, teori kritis, dan kegiatan PMII Adhum."
    ),
    BEDAH_BUKU(
        key = "bedah_buku",
        title = "Bedah Buku",
        groupName = "Lainnya",
        description = "Rekaman, catatan, dan ringkasan hasil forum diskusi buku rutin."
    ),
    DISKUSI(
        key = "diskusi",
        title = "Diskusi",
        groupName = "Lainnya",
        description = "Ringkasan materi kajian mingguan dan diskusi publik bersama narasumber."
    ),
    PODCAST(
        key = "podcast",
        title = "Podcast",
        groupName = "Lainnya",
        description = "Obrolan santai tapi serius mengenai isu terkini bersama kader Adhum."
    ),
    MODUL(
        key = "modul",
        title = "Modul",
        groupName = "Arsip",
        description = "Bahan bacaan dan modul pengantar materi Sekolah Kajian Budaya."
    ),
    TOR(
        key = "tor",
        title = "TOR",
        groupName = "Arsip",
        description = "Arsip Terms of Reference (TOR) kegiatan dan diskusi."
    ),
    FOTO(
        key = "foto",
        title = "Foto",
        groupName = "Arsip",
        description = "Dokumentasi foto kegiatan Sekolah Kajian Budaya."
    ),
    VIDEO(
        key = "video",
        title = "Video",
        groupName = "Arsip",
        description = "Dokumentasi video kajian dan forum budaya."
    ),
    KAJIAN_PENDIDIKAN(
        key = "kajian_pendidikan",
        title = "Pendidikan",
        groupName = "Kajian",
        description = "Kajian kritis mengenai sistem pendidikan, pedagogi, dan literasi.",
        isComingSoon = true
    ),
    KAJIAN_POLITIK(
        key = "kajian_politik",
        title = "Politik",
        groupName = "Kajian",
        description = "Kajian relasi kuasa, kebijakan publik, dan gerakan mahasiswa.",
        isComingSoon = true
    ),
    KAJIAN_TEKNOLOGI(
        key = "kajian_teknologi",
        title = "Teknologi",
        groupName = "Kajian",
        description = "Kajian budaya digital, algoritma, dan masyarakat informasi.",
        isComingSoon = true
    ),
    KAJIAN_KULTUR(
        key = "kajian_kultur",
        title = "Kultur",
        groupName = "Kajian",
        description = "Kajian tradisi, identitas budaya, dan studi kultural kontemporer.",
        isComingSoon = true
    );

    companion object {
        fun fromKey(key: String): SectionCategory =
            entries.find { it.key == key } ?: ESSAY
    }
}

data class PublicationItem(
    val id: String,
    val section: SectionCategory,
    val badgeLabel: String,
    val title: String,
    val date: String,
    val authors: String,
    val snippet: String,
    val paragraphs: List<String>,
    val isPoetry: Boolean = false,
    val poemSignature: String = "",
    val externalDocUrl: String? = null,
    val externalDocLabel: String = "Buka Dokumen Lengkap",
    val hasUnavailableLocalDoc: Boolean = false,
    val hashtags: List<String> = emptyList(),
    @param:DrawableRes val galleryImages: List<Int> = emptyList()
)

data class AnnouncementStage(
    val phase: String,
    val dateRange: String
)

data class PaymentMethod(
    val label: String,
    val accountNumber: String,
    val accountHolder: String
)

data class RegistrationAnnouncement(
    val badge: String,
    val title: String,
    val themeTitle: String,
    val themeParagraphs: List<String>,
    val stages: List<AnnouncementStage>,
    val htmAmount: String,
    val htmNote: String,
    val paymentMethods: List<PaymentMethod>,
    val contactName: String,
    val contactPhone: String,
    val registrationFormUrl: String,
    @param:DrawableRes val pamphletImage: Int,
    @param:DrawableRes val timelineImages: List<Int>
)

enum class InfoPageId(val id: String, val title: String) {
    ABOUT("about", "Tentang Kami"),
    CONTACT("contact", "Kontak Kami"),
    KERJASAMA("kerjasama", "Kerjasama & Portofolio"),
    SUBMIT("submit", "Undangan Menulis"),
    DONATE("donate", "Dukung Sekbud (Premium)"),
    TOS("tos", "Syarat & Ketentuan"),
    PRIVACY("privacy", "Kebijakan Privasi");

    companion object {
        fun fromId(id: String): InfoPageId =
            entries.find { it.id == id } ?: ABOUT
    }
}

data class InfoLinkAction(
    val label: String,
    val url: String
)

data class InfoSection(
    val heading: String,
    val paragraphs: List<String>,
    val bullets: List<String> = emptyList(),
    val links: List<InfoLinkAction> = emptyList()
)

data class InfoPageContent(
    val id: InfoPageId,
    val badge: String,
    val title: String,
    val intro: String,
    val sections: List<InfoSection>
)
