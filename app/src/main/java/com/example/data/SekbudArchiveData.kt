package com.example.data

import com.example.R
import com.example.model.AnnouncementStage
import com.example.model.InfoLinkAction
import com.example.model.InfoPageContent
import com.example.model.InfoPageId
import com.example.model.InfoSection
import com.example.model.PaymentMethod
import com.example.model.PublicationItem
import com.example.model.RegistrationAnnouncement
import com.example.model.SectionCategory

object SekbudArchiveData {

    val bulletins: List<PublicationItem> = listOf(
        PublicationItem(
            id = "bulletin-10-06-2026",
            section = SectionCategory.BULLETIN,
            badgeLabel = "BULETIN PERDANA",
            title = "Von Der Tradition Zur Innovation: Menakar Arah Literasi Digital di Era Modern",
            date = "10 Juni 2026",
            authors = "Sekolah Kajian Budaya",
            snippet = "Pendidikan dan kebudayaan adalah dua roda yang menggerakkan peradaban manusia. Dalam edisi buletin perdana ini, Sekolah Kajian Budaya mengangkat tema besar \"Von Der Tradition Zur Innovation\"...",
            paragraphs = listOf(
                "Pendidikan dan kebudayaan adalah dua roda yang menggerakkan peradaban manusia. Dalam edisi buletin perdana ini, Sekolah Kajian Budaya mengangkat tema besar \"Von Der Tradition Zur Innovation\". Tema ini menjadi refleksi kritis atas perjalanan budaya yang terus bergerak dan beradaptasi di tengah arus globalisasi dan digitalisasi yang begitu cepat.",
                "Saat ini, kita dihadapkan pada realitas yang cukup mengkhawatirkan di mana ruang-ruang intelektual mahasiswa perlahan mengalami penyempitan. Tradisi membaca, diskusi mendalam, dan produksi pengetahuan kritis mulai tergeser secara masif oleh budaya instan. Budaya hari ini tidak lagi bergerak dalam ruang yang stabil dan tradisional, melainkan bertransformasi akibat arus algoritma media sosial dan kapitalisme media.",
                "Akibatnya, generasi muda lebih sering diposisikan hanya sebagai konsumen informasi daripada produsen pengetahuan. Berbagai fenomena budaya kontemporer kerap kali hanya diterima sebagai tren semata, tanpa adanya pembacaan kritis terhadap struktur sosial dan kepentingan penguasa yang bekerja di baliknya.",
                "Berangkat dari kegelisahan tersebut, Sekolah Kajian Budaya hadir bukan sekadar sebagai forum diskusi akademik biasa, melainkan sebagai ruang kaderisasi intelektual dan pembentukan kesadaran kritis. Melalui catatan buletin di bawah ini, kami mengajak seluruh rekan-rekan mahasiswa untuk membedah fenomena tersebut agar kita tidak mudah terombang-ambing oleh zaman, dan perlahan kembali membentuk budaya yang produktif dan dicita-citakan.",
                "Selamat membaca lembar demi lembar catatan kami berikut ini:"
            ),
            galleryImages = listOf(
                R.drawable.bulletin_1,
                R.drawable.bulletin_2,
                R.drawable.bulletin_3,
                R.drawable.bulletin_4
            )
        ),
        PublicationItem(
            id = "bulletin-jurgen-habermas",
            section = SectionCategory.BULLETIN,
            badgeLabel = "BULETIN 12 JUNI",
            title = "Jurgen Habermas: Telaah Atas Teori Public Sphere",
            date = "12 Juni 2026",
            authors = "Sekolah Kajian Budaya",
            snippet = "Demokrasi yang sehat menuntut lebih dari sekadar bilik suara; ia mensyaratkan adanya ruang dialog yang bebas, rasional, dan setara melalui teori public sphere Jurgen Habermas...",
            paragraphs = listOf(
                "Demokrasi yang sehat menuntut lebih dari sekadar bilik suara; ia mensyaratkan adanya ruang dialog yang bebas, rasional, dan setara. Melalui teori public sphere (ruang publik), sosiolog dan filsuf Jerman, Jurgen Habermas, menguraikan bahwa ruang publik merupakan arena krusial dalam masyarakat. Di arena inilah warga negara berkumpul untuk memperdebatkan berbagai isu dan kepentingan bersama tanpa bayang-bayang dominasi negara maupun jeratan kapitalisme pasar.",
                "Ruang publik yang ideal berfungsi sebagai laboratorium bagi lahirnya opini publik yang murni. Dalam konsepsi Habermas, ruang ini murni digerakkan oleh kekuatan rasionalitas (argumentative rationality). Artinya, seberapa berharga dan diterimanya sebuah gagasan tidak pernah ditentukan oleh seberapa tinggi status sosial, seberapa melimpah kekayaan, atau seberapa besar jabatan politik seseorang, melainkan semata-mata dari kekuatan argumen yang dilontarkannya.",
                "Lewat mahakaryanya, The Structural Transformation of the Public Sphere, Habermas mengajak kita menelusuri sejarah Eropa modern. Ia menunjukkan bagaimana kedai kopi, salon sastra, forum diskusi, hingga media cetak masa lalu sukses menjadi instrumen penting bagi masyarakat sipil untuk bersikap kritis dalam mengontrol kekuasaan politik.",
                "Meski demikian, Habermas juga memberikan peringatan keras akan kondisi kita saat ini. Ruang publik yang pada mulanya bersifat deliberatif (penuh diskusi mendalam) dan partisipatif, secara tragis mulai mengalami distorsi. Di era kiwari, ruang tersebut terus tergerus dan dimanipulasi oleh logika instan media massa, kalkulasi profit pasar komersial, serta propaganda kepentingan politik pragmatis."
            ),
            galleryImages = listOf(
                R.drawable.bulletin3_1,
                R.drawable.bulletin3_2,
                R.drawable.bulletin3_3,
                R.drawable.bulletin3_4
            )
        ),
        PublicationItem(
            id = "bulletin-sastra-perlawanan",
            section = SectionCategory.BULLETIN,
            badgeLabel = "BULETIN 12 JUNI",
            title = "Sastra Perlawanan: Sastra Sebagai Instrumen Kritik & Emansipasi",
            date = "12 Juni 2026",
            authors = "Sekolah Kajian Budaya",
            snippet = "Sastra bukan sekadar tulisan indah yang memanjakan imajinasi pembaca. Dalam sejarah panjang peradaban, sastra mengambil peran penting sebagai medium emansipasi dan kritik...",
            paragraphs = listOf(
                "Sastra bukan sekadar tulisan indah yang memanjakan imajinasi pembaca. Pertanyaan mendasar sering kali muncul: Mengapa kekuasaan yang dipersenjatai dengan kekuatan penuh justru sering kali merasa terancam dan takut pada karya sastra, buku, maupun bait-bait puisi? Mengapa sepanjang lintasan sejarah, banyak penulis yang dibungkam, dipenjara, bahkan diasingkan jauh dari tanah airnya karena tulisan-tulisan mereka?",
                "Jawabannya terletak pada hakikat karya itu sendiri: sastra tidak pernah sepenuhnya netral. Di balik setiap cerita, bait puisi, alur novel, dan naskah drama, selalu bermukim pergulatan gagasan yang secara perlahan mampu membentuk—sekaligus membongkar—cara manusia dalam memahami dunianya.",
                "Dalam sejarah panjang peradaban umat manusia, sastra telah mengambil peran penting sebagai medium emansipasi. Ia menjadi suara paling lantang bagi mereka yang tertindas untuk menyampaikan pengalaman pahit, mengkritik ketidakadilan struktural, serta menantang narasi-narasi dominan yang secara terus-menerus diproduksi oleh kekuasaan otoriter. Melalui sastra, perlawanan tidak hanya direkam, tetapi juga diwariskan kepada generasi berikutnya."
            ),
            hashtags = listOf(
                "#SEKBUD", "#SASTRA", "#PMIIAdhum", "#CABANGKOTA",
                "#INSANULULALBAB", "#TANGANTERKEPAL", "#DANMAJUKEMUKA"
            ),
            galleryImages = listOf(
                R.drawable.bulletin2_1,
                R.drawable.bulletin2_2,
                R.drawable.bulletin2_3
            )
        )
    )

    val moduls: List<PublicationItem> = listOf(
        PublicationItem(
            id = "modul-karl-marx",
            section = SectionCategory.MODUL,
            badgeLabel = "ARSIP MODUL",
            title = "Filsafat Materialisme Karl Marx",
            date = "2026",
            authors = "Irzum Farihah",
            snippet = "Modul ini membahas pendekatan materialisme historis Karl Marx yang berlandaskan pada dalil bahwa produksi dan distribusi barang merupakan basis dari eksistensi manusia...",
            paragraphs = listOf(
                "Modul ini membahas pendekatan materialisme historis Karl Marx yang berlandaskan pada dalil bahwa produksi dan distribusi barang merupakan basis dari eksistensi manusia. Analisis ini meninjau bagaimana faktor ekonomi menentukan suprastruktur masyarakat seperti ilmu, filsafat, ideologi, dan agama.",
                "Tulisan ini mengeksplorasi secara mendalam epistemologi Dialectical and Historical Materialism serta bagaimana pertentangan kelas sosial menjadi penggerak perubahan sejarah."
            ),
            externalDocUrl = "https://drive.google.com/file/d/15d45fZZh24K0UKv_UZk65L-m4k7xLeVK/view?usp=drive_link",
            externalDocLabel = "Baca Modul Lengkap (Google Drive)"
        ),
        PublicationItem(
            id = "modul-agitasi-propaganda",
            section = SectionCategory.MODUL,
            badgeLabel = "ARSIP MODUL",
            title = "Agitasi & Propaganda Media",
            date = "2026",
            authors = "Jaja Zaenudin",
            snippet = "Modul ini mengeksplorasi penggunaan agitasi dan propaganda media secara sadar sebagai alat untuk membongkar distorsi realitas dalam konsep simulacra dan hiperrealitas Jean Baudrillard...",
            paragraphs = listOf(
                "Modul ini mengeksplorasi penggunaan agitasi dan propaganda media secara sadar sebagai alat untuk membongkar distorsi realitas dalam konsep simulacra dan hiperrealitas Jean Baudrillard."
            ),
            externalDocUrl = "https://docs.google.com/document/d/1jrudtLmqiR1HgiLfdPw7dwBXZX-SYtGP/edit?usp=drive_link",
            externalDocLabel = "Baca Modul Lengkap (Google Drive)"
        ),
        PublicationItem(
            id = "modul-simulakra-hiperrealitas",
            section = SectionCategory.MODUL,
            badgeLabel = "ARSIP MODUL",
            title = "Pengantar Simulakra & Hiperrealitas",
            date = "2026",
            authors = "Dhery Ane",
            snippet = "Modul ini merupakan pengantar komprehensif mengenai pemikiran Jean Baudrillard tentang kondisi masyarakat postmodern dan bagaimana citra telah menggantikan realitas empiris...",
            paragraphs = listOf(
                "Modul ini merupakan pengantar komprehensif mengenai pemikiran Jean Baudrillard tentang kondisi masyarakat postmodern dan bagaimana citra telah menggantikan realitas empiris."
            ),
            hasUnavailableLocalDoc = true
        )
    )

    val registrationAnnouncement = RegistrationAnnouncement(
        badge = "PENGUMUMAN PENDAFTARAN",
        title = "Pendaftaran SEKBUD 2026",
        themeTitle = "Tema: \"Von der Tradition zur Innovation\"",
        themeParagraphs = listOf(
            "Kebudayaan adalah cermin peradaban. Sebuah jembatan yang menghubungkan nilai-nilai luhur masa lalu dengan proyeksi masa depan. Sebagai insan akademis yang mengemban amanah intelektual sekaligus spiritual, memahami dinamika sosial-budaya bukan sekadar pilihan literasi, melainkan sebuah tanggung jawab moral untuk merawat nalar kritis di tengah derasnya arus zaman.",
            "Dengan tema \"Von der Tradition zur Innovation\" (Dari Tradisi Menuju Inovasi), Sekolah Kajian Budaya (SEKBUD) hadir sebagai ruang dialektika yang inklusif dan mendalam."
        ),
        stages = listOf(
            AnnouncementStage("Pendaftaran", "08 – 12 Juni 2026"),
            AnnouncementStage("Pra-Sekbud", "13 – 15 Juni 2026"),
            AnnouncementStage("Wawancara / Screening", "16 – 17 Juni 2026"),
            AnnouncementStage("Pelaksanaan SEKBUD", "18 – 21 Juni 2026")
        ),
        htmAmount = "Rp 50.000",
        htmNote = "Berlaku untuk Peserta Internal & Peserta Eksternal",
        paymentMethods = listOf(
            PaymentMethod(
                label = "Bank BSI",
                accountNumber = "7270716398",
                accountHolder = "No. Rekening BSI"
            ),
            PaymentMethod(
                label = "Digital Wallet DANA",
                accountNumber = "089699045404",
                accountHolder = "+62 89699045404"
            )
        ),
        contactName = "Tebi Deliana",
        contactPhone = "089699045404",
        registrationFormUrl = "https://docs.google.com/forms/d/e/1FAIpQLScl0hTObVcDJeUyr25xJkFasYtUuzE_wBl54x5W9lJM7oyKOA/viewform?usp=header",
        pamphletImage = R.drawable.pamflet_pendaftaran,
        timelineImages = listOf(R.drawable.timeline_1, R.drawable.timeline_2)
    )

    val infoPages: Map<InfoPageId, InfoPageContent> = mapOf(
        InfoPageId.ABOUT to InfoPageContent(
            id = InfoPageId.ABOUT,
            badge = "TENTANG KAMI",
            title = "Tentang Sekolah Kajian Budaya",
            intro = "Sekolah Kajian Budaya adalah ruang publikasi, dokumentasi, dan pembelajaran yang memuat tulisan, arsip, opini, puisi, diskusi, serta berbagai kegiatan kebudayaan. Platform ini disiapkan sebagai tempat merawat gagasan dan menyusun kembali percakapan intelektual yang lahir dari lingkungan gerakan PMII ADHUM.",
            sections = listOf(
                InfoSection(
                    heading = "1. Apa yang Kami Kerjakan",
                    paragraphs = listOf(
                        "Kami menampung dan menata konten yang berkaitan dengan literasi budaya, karya tulis, arsip kegiatan, serta informasi organisasi. Tujuannya adalah membuat konten lebih mudah ditemukan, dibaca ulang, dan dimanfaatkan oleh kader maupun pembaca umum."
                    )
                ),
                InfoSection(
                    heading = "2. Arah Gerakan",
                    paragraphs = listOf(
                        "Fokus kami adalah mendorong tradisi intelektual yang rapi, kritis, dan terbuka. Melalui publikasi yang sederhana namun konsisten, Sekolah Kajian Budaya ingin membantu membangun ruang diskusi yang sehat sekaligus menjaga jejak kegiatan komunitas tetap terdokumentasi."
                    )
                ),
                InfoSection(
                    heading = "3. Konteks Komunitas",
                    paragraphs = listOf(
                        "Platform ini dijalankan dalam ekosistem PMII Rayon Adab dan Humaniora UIN Sunan Gunung Djati Bandung. Karena itu, isinya banyak berkaitan dengan kegiatan kader, publikasi internal, dan jejaring kebudayaan yang tumbuh dari komunitas tersebut."
                    )
                ),
                InfoSection(
                    heading = "Informasi Lanjutan",
                    paragraphs = listOf(
                        "Jika Anda ingin mengenal arah kerja sama, dokumentasi kegiatan, atau ruang publikasi yang tersedia, seluruh informasi dasar sudah ditata di halaman-halaman lain dalam aplikasi ini."
                    )
                )
            )
        ),
        InfoPageId.CONTACT to InfoPageContent(
            id = InfoPageId.CONTACT,
            badge = "KONTAK KAMI",
            title = "Kanal Resmi & Kontak",
            intro = "Terhubung dengan Sekolah Kajian Budaya dan PMII Rayon Adab dan Humaniora UIN Sunan Gunung Djati Bandung melalui kanal resmi berikut.",
            sections = listOf(
                InfoSection(
                    heading = "YouTube — PMII ADHUM Channel",
                    paragraphs = listOf("Saluran resmi dokumentasi kegiatan dan publikasi audio-visual."),
                    links = listOf(
                        InfoLinkAction("Buka YouTube PMII ADHUM", "https://www.youtube.com/@pmiiadhumchanel5809")
                    )
                ),
                InfoSection(
                    heading = "Instagram Rayon Adab dan Humaniora",
                    paragraphs = listOf("Akun Instagram resmi Rayon Adab dan Humaniora untuk informasi kegiatan, publikasi, dan agenda komunitas."),
                    links = listOf(
                        InfoLinkAction("Kunjungi @pmiiadhum", "https://instagram.com/pmiiadhum")
                    )
                ),
                InfoSection(
                    heading = "Instagram KOPRI Adab dan Humaniora",
                    paragraphs = listOf("Akun Instagram KOPRI Adab dan Humaniora untuk mengikuti kabar, dokumentasi, dan informasi terbaru."),
                    links = listOf(
                        InfoLinkAction("Kunjungi @kopriadhum", "https://instagram.com/kopriadhum")
                    )
                ),
                InfoSection(
                    heading = "Email Redaksi",
                    paragraphs = listOf("sekolahkajianbudayarayonadab@gmail.com"),
                    links = listOf(
                        InfoLinkAction("Kirim Email", "mailto:sekolahkajianbudayarayonadab@gmail.com")
                    )
                ),
                InfoSection(
                    heading = "Alamat & Telepon",
                    paragraphs = listOf("Coming soon.")
                )
            )
        ),
        InfoPageId.KERJASAMA to InfoPageContent(
            id = InfoPageId.KERJASAMA,
            badge = "KERJASAMA & PORTOFOLIO",
            title = "Kerjasama & Portofolio",
            intro = "Halaman ini ditujukan untuk undangan kerjasama seputar kegiatan kebudayaan, literasi, diskusi publik, dokumentasi, dan agenda komunitas. Sekolah Kajian Budaya dikelola di bawah naungan Pergerakan Mahasiswa Islam Indonesia Rayon Adab dan Humaniora UIN Sunan Gunung Djati Bandung.",
            sections = listOf(
                InfoSection(
                    heading = "Undangan Kerjasama",
                    paragraphs = listOf(
                        "Hubungi tim redaksi kami melalui email resmi untuk pengajuan kemitraan program atau kegiatan kebudayaan."
                    ),
                    links = listOf(
                        InfoLinkAction("Hubungi Tim via Email", "mailto:sekolahkajianbudayarayonadab@gmail.com")
                    )
                ),
                InfoSection(
                    heading = "Portofolio Kegiatan",
                    paragraphs = listOf(
                        "Kami terbuka untuk kolaborasi dalam bentuk liputan kegiatan, publikasi bersama, kelas diskusi, workshop, penerbitan buletin, serta program kerja kebudayaan yang memperluas jejaring gerakan."
                    )
                ),
                InfoSection(
                    heading = "Arah Kolaborasi",
                    paragraphs = listOf(
                        "Jika Anda ingin mengajukan konsep kegiatan, silakan sertakan deskripsi program, tujuan, waktu pelaksanaan, bentuk kontribusi yang diharapkan, dan kontak person agar proses tindak lanjut lebih cepat."
                    )
                )
            )
        ),
        InfoPageId.SUBMIT to InfoPageContent(
            id = InfoPageId.SUBMIT,
            badge = "UNDANGAN MENULIS",
            title = "Kirim Karya Tulis",
            intro = "Sekolah Kajian Budaya menerima pengiriman karya tulis dari semua jenis: essay, opini, cerpen, puisi, review buku, catatan kebudayaan, dokumentasi kegiatan, dan bentuk tulisan lain yang relevan dengan semangat literasi budaya.",
            sections = listOf(
                InfoSection(
                    heading = "Alamat Pengiriman",
                    paragraphs = listOf(
                        "Silakan kirim karya Anda ke email sekolahkajianbudayarayonadab@gmail.com. Sertakan judul karya, nama penulis, bio singkat, dan jika perlu tautan sumber pendukung agar proses kurasi lebih mudah."
                    ),
                    links = listOf(
                        InfoLinkAction("Kirim Karya via Email", "mailto:sekolahkajianbudayarayonadab@gmail.com")
                    )
                ),
                InfoSection(
                    heading = "Catatan Editorial",
                    paragraphs = listOf(
                        "Tim redaksi akan meninjau naskah yang masuk dan menghubungi penulis jika karya layak tayang atau membutuhkan penyesuaian ringan. Kami mendorong karya yang orisinal, jelas, dan sesuai dengan visi Sekolah Kajian Budaya."
                    )
                )
            )
        ),
        InfoPageId.DONATE to InfoPageContent(
            id = InfoPageId.DONATE,
            badge = "PREMIUM",
            title = "Dukung Sekbud",
            intro = "Halaman Premium disiapkan sebagai ruang dukungan bagi pembaca dan mitra yang ingin membantu keberlanjutan publikasi, dokumentasi, dan pengembangan konten Sekolah Kajian Budaya.",
            sections = listOf(
                InfoSection(
                    heading = "Untuk Apa Dukungan Ini?",
                    paragraphs = listOf(
                        "Dukungan membantu pemeliharaan platform, pengarsipan konten, dan produksi karya baru. Kontribusi diarahkan pada pengembangan konten dan distribusi karya."
                    )
                ),
                InfoSection(
                    heading = "Akses Premium",
                    paragraphs = listOf(
                        "Konten premium dapat berkembang seiring kebutuhan komunitas. Untuk saat ini halaman ini menjadi pengantar bagi dukungan sukarela dan kemungkinan program dukungan di masa depan."
                    ),
                    links = listOf(
                        InfoLinkAction("Hubungi Redaksi untuk Dukungan", "mailto:sekolahkajianbudayarayonadab@gmail.com")
                    )
                )
            )
        ),
        InfoPageId.TOS to InfoPageContent(
            id = InfoPageId.TOS,
            badge = "KETENTUAN LAYANAN",
            title = "Syarat & Ketentuan",
            intro = "Halaman ini menjelaskan aturan dasar penggunaan layanan Sekolah Kajian Budaya. Karena bersifat informatif dan berbasis konten, ketentuannya dibuat sederhana agar mudah dibaca dan dipahami.",
            sections = listOf(
                InfoSection(
                    heading = "1. Penggunaan Layanan",
                    paragraphs = listOf(
                        "Seluruh konten disediakan untuk tujuan informasi, literasi, dokumentasi, dan publikasi kegiatan kebudayaan. Pengunjung dipersilakan membaca dan menelusuri halaman selama penggunaan dilakukan secara wajar dan sesuai tujuan."
                    )
                ),
                InfoSection(
                    heading = "2. Tanggung Jawab Pengguna",
                    paragraphs = listOf(
                        "Pengunjung tidak diperkenankan menggunakan layanan ini untuk tindakan yang melanggar hukum, merusak sistem, menyebarkan konten berbahaya, atau mengganggu akses pihak lain. Jika ada konten yang dikirimkan pengguna, tanggung jawab atas isi kiriman tetap berada pada pengirimnya."
                    )
                ),
                InfoSection(
                    heading = "3. Perubahan Ketentuan",
                    paragraphs = listOf(
                        "Ketentuan dapat diperbarui sewaktu-waktu mengikuti kebutuhan operasional, perkembangan konten, atau penyesuaian regulasi yang berlaku. Versi terbaru akan ditampilkan langsung di halaman ini agar tetap transparan."
                    )
                ),
                InfoSection(
                    heading = "Persetujuan",
                    paragraphs = listOf(
                        "Dengan tetap mengakses aplikasi ini, pengunjung dianggap memahami dan menerima ketentuan yang berlaku di halaman ini."
                    )
                )
            )
        ),
        InfoPageId.PRIVACY to InfoPageContent(
            id = InfoPageId.PRIVACY,
            badge = "KEBIJAKAN PRIVASI",
            title = "Kebijakan Privasi",
            intro = "Sekolah Kajian Budaya dibangun sebagai platform statis untuk publikasi, arsip, dan dokumentasi konten. Karena sifatnya sederhana, halaman ini menjelaskan langsung bagaimana aplikasi bekerja dan bagaimana data pengunjung diperlakukan.",
            sections = listOf(
                InfoSection(
                    heading = "1. Ruang Lingkup Layanan",
                    paragraphs = listOf(
                        "Aplikasi ini menampilkan konten informatif tanpa sistem login, tanpa profil pengguna, dan tanpa fitur interaksi yang memerlukan pembuatan akun. Pengunjung hanya membaca konten yang tersedia secara lokal maupun tautan sumber yang disediakan."
                    )
                ),
                InfoSection(
                    heading = "2. Data yang Diproses",
                    paragraphs = listOf(
                        "Aplikasi ini tidak mengumpulkan data pribadi secara aktif, tidak memakai cookies analitik, tidak menyimpan pelacakan sesi, dan tidak menjalankan pelacakan perilaku pengguna. Jika Anda menghubungi kami melalui email atau kanal sosial, data yang Anda kirimkan hanya digunakan untuk merespons pesan tersebut."
                    )
                ),
                InfoSection(
                    heading = "3. Prinsip Dasar Pengelolaan",
                    paragraphs = listOf(
                        "Prinsip kami adalah menjaga layanan tetap sederhana, transparan, dan ringan. Karena itu, kami tidak membuat pengumpulan data tersembunyi atau mekanisme pengawasan pengguna. Fokus utama tetap pada publikasi konten budaya, arsip, dan informasi komunitas."
                    )
                ),
                InfoSection(
                    heading = "Pembaruan Kebijakan",
                    paragraphs = listOf(
                        "Jika di masa depan ada perubahan pada fitur atau cara pengolahan data, halaman ini akan diperbarui agar tetap jelas dan mudah dipahami."
                    )
                )
            )
        )
    )
}
