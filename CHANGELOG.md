# Changelog

## v10.0.0

Senja Lumbung: identitas visual baru Kalkulasa dengan koral senja sebagai warna aksi, tinta teal dalam untuk hero, dan gerakan yang lebih hidup.

### Fitur baru

- **Palet Senja Lumbung.** Koral senja menggantikan teal sebagai warna primer untuk tombol dan kasir, teal dalam menjadi warna sekunder dan permukaan hero, kertas hangat tetap menjadi kanvas, dan mode gelap memakai cokelat hangat dengan aksen koral terang. Kontras teks utama terverifikasi di atas 4.5:1 pada mode terang dan gelap.
- **Dock navigasi gelap mengambang.** Lima tab kini berada di dalam kapsul tinta gelap; tab aktif ditandai kapsul koral berisi dengan ikon dan label terang, dipilih, dan membesar dengan spring ekspresif, disertai haptic tick seperti sebelumnya.
- **Hero Beranda bercincin lumbung.** Permukaan hero memakai gradasi tiga warna dari tinta teal ke biru dalam, cincin konsentris koral di sudut kanan atas, titik penanda senja, sudut asimetris, angka omzet yang naik dengan animasi hitung, dan pill laba bersih tetap terbaca sebagai teks.
- **Animasi masuk bertahap di Beranda.** Sapaan, banner backup, hero, statistik, aksi cepat, target, skor kesehatan, piutang, dan tren masuk bergantian dengan fade, kenaikan 18dp, dan skala dari 0.97, lalu berhenti total saat kurangi gerak aktif.
- **Bar kasir berdenyut.** Total pada bar kasir membesar sesaat dengan spring setiap item ditambahkan, dengan sudut asimetris yang sama seperti kartu lain.
- **Widget layar utama bergaya senja.** Kartu widget memakai latar kertas hangat ber-stroke, tombol Kasir koral dengan teks terang, dan tombol Stok pasir dengan teks tinta.

### Peningkatan

- **Bentuk ekspresif di seluruh aplikasi.** Radius kartu naik menjadi 28dp dengan sudut bawah mulai yang lebih tenang, field pencarian menjadi squircle 20dp, medali ikon menjadi squircle 35 persen, dan tombol pengaturan berprofil sama.
- **Komponen bersama diperbarui.** StatCard mendapat aksen gradasi koral, amber, dan teal di bagian atas; header seksi memakai garis gradasi vertikal; kartu memakai permukaan paling terang dengan border lebih halus; filter chip terpilih mengikuti koral; grafik batang memakai sudut 14dp dan donut memakai goresan 30px.
- **Bar chart kini bertukar peran warna.** Batang tidak terpilih memakai koral dan batang terpilih memakai teal, tetap disertai ringkasan teks hari terpilih untuk TalkBack.
- **Golden screenshot komponen diperbarui** agar tetap menjadi referensi visual yang akurat.

## v9.9.0

Wajah baru Kalkulasa: sistem desain, navigasi dan layar utama yang lebih segar.

### Fitur baru

- **Sistem desain Lumbung yang diperbarui.** Palet teal, krem dan amber dikalibrasi ulang untuk mode terang dan gelap, dengan skala tipografi yang lebih ekspresif, angka tabular, radius kartu yang lebih lembut dan token gerak berbasis spring.
- **Dock navigasi mengambang.** Lima tab hidup dalam dock kapsul dengan indikator seleksi beranimasi, ikon yang membesar halus, haptic tick, semantik tab untuk TalkBack, dan rail khusus tablet tetap tersedia.
- **Beranda bento baru.** Hero omzet bergradasi dengan sparkline tujuh hari dan pill laba bersih, kartu statistik, aksi cepat ringkas, target dengan progress bar bergradasi, cincin skor kesehatan usaha, ringkasan piutang, chart tren dengan garis laba dan produk terlaris berperingkat.
- **Keuangan dan Laporan lebih hidup.** Saldo kas tampil di hero bergradasi bersama chip piutang dan hutang, menu keuangan memakai medali ikon dan badge, laporan untung rugi menonjolkan laba bersih dan margin, dan halaman laporan kini bisa digulir.
- **Onboarding dan layar kunci baru.** Mark merek digambar sebagai vektor Compose, animasi masuk bertahap, catatan privasi data lokal, serta getaran halus saat PIN salah.
- **Bar kasir ringkas bergradasi** dengan total besar dan tombol bayar yang kontras.

### Peningkatan

- **Komponen bersama didesain ulang.** Kartu, baris daftar, chip, skeleton shimmer, empty state, error state, bar chart dan donut chart kini memakai aksen amber, border halus dan animasi yang menghormati pengaturan kurangi gerak.
- **Golden screenshot komponen diperbarui** agar tetap menjadi referensi visual yang akurat.

## v9.8.0

Penyempurnaan cakupan test dan kerapian tampilan Kalkulasa.

### Peningkatan

- **Unit test untuk enam use case yang tersisa.** Deposit (sisa terbatas nol, total, validasi penarikan), Member (tier, diskon per tier, subtotal tidak positif), Poin Loyaltias (pembulatan ke bawah per seribu, total negatif), Keuangan Lanjutan (persentase budget terbatas 100, selisih kas, status), Promosi Lanjutan (voucher nominal/persen dengan batas, harga grosir, PPN 11 persen, validasi voucher), dan Struk (header, item, desimal qty, baris diskon, label metode bayar).
- **Test duplikat lama digabung.** `V3PromosiUseCaseTest` dihapus karena isinya tercakup penuh oleh tiga test baru yang lebih menyeluruh.
- **Empty state lebih rapi.** Teks isi tidak lagi dirender saat kosong.
- **Daftar Stok beranimasi.** Baris produk menganimasikan penempatan saat filter atau data berubah, konsisten dengan daftar lain.

## v9.7.0

Penyempurnaan pencarian riwayat Kalkulasa.

### Fitur baru

- **Pencarian di Riwayat Penjualan.** Kolom cari menyaring riwayat berdasarkan ID transaksi atau metode bayar langsung di database lewat Paging 3, dengan debounce 150ms. Total omzet periode disembunyikan saat pencarian aktif agar tidak menyesatkan.

### Peningkatan

- **Query paging pencarian di DAO** sehingga ribuan transaksi tetap dimuat per halaman 30, bukan sekaligus.

## v9.6.0

Penyempurnaan interaksi dan performa komposisi Kalkulasa.

### Fitur baru

- **Pull to refresh di Beranda.** Menarik daftar ke bawah memuat ulang ringkasan, tren, dan saldo; indikator tersembunyi begitu state baru tiba.

### Peningkatan

- **Konfigurasi stabilitas Compose.** Model domain yang immutable (Product, Sale, Customer, dan lainnya) dideklarasikan stabil lewat `compose-stability.conf`, mengurangi rekombinasi yang tidak perlu di layar yang memakainya.
- **Riwayat Keuangan beranimasi.** Baris riwayat kini menganimasikan penempatan saat daftar berubah, konsisten dengan daftar lain.

## v9.5.0

Fase penutup kedua Kalkulasa Hidup dan Halus: badge data langsung dan lokalisasi.

### Fitur baru

- **Badge piutang dan hutang di hub Keuangan.** Kartu menu Piutang dan Hutang menampilkan total belum lunas dalam rupiah bila lebih dari nol, langsung dari flow DAO yang sudah ada.

### Peningkatan

- **Label barcode menjadi resource** sehingga konsisten dengan string lain di aplikasi.
- **Baseline Profile digenerate ulang lewat Gradle Managed Device** dengan generator yang diperkuat: 2.473 KB, terpasang di APK release.

## v9.4.0

Fase penutup Kalkulasa Hidup dan Halus: audit aksesibilitas.

### Peningkatan

- **Section header menjadi heading semantik.** TalkBack dapat melompat antar seksi di seluruh aplikasi.
- **Kartu statistik dibaca sebagai satu kesatuan.** Label dan nilai dibacakan bersama dalam satu fokus, bukan dua.
- **Content type pada daftar lazy.** Grid kasir dan riwayat penjualan menandai tipe kontennya sehingga Compose memakai ulang komposisi lebih efisien saat menggulir.

## v9.3.0

Fase adaptif Kalkulasa Hidup dan Halus.

### Fitur baru

- **Master-detail Stok di layar lebar.** Pada lebar 840dp ke atas, daftar produk tampil di kiri dan detail produk terpilih tampil permanen di kanan; ponsel tetap memakai bottom sheet. Isi detail dipakai ulang oleh kedua tampilan.
- **Screenshot skala font besar.** StatCard direkam pada font scale 1.3x sebagai bukti tidak ada teks terpotong saat pengguna memperbesar huruf.

### Peningkatan

- **Grid Keuangan adaptif.** Kolom kini mengikuti lebar layar minimal 160dp per kartu, sehingga tablet menampilkan lebih dari dua kolom dan ponsel tetap dua.

## v9.2.0

Fase penutup Kalkulasa Hidup dan Halus: onboarding, screenshot test, dan profil.

### Fitur baru

- **Onboarding menampilkan manfaat utama.** Tiga baris berikon menjelaskan kasir dengan stok otomatis, stok masuk dengan modal otomatis, dan laporan untung serta saldo kas.
- **Screenshot test diperluas.** Bar chart, donut komposisi dalam mode gelap, serta error dan empty state kini memiliki referensi PNG yang diverifikasi pada setiap unit test, di samping StatCard terang/gelap dan field bersama.

### Peningkatan

- **Generator Baseline Profile lebih tahan**: node UI dicari ulang lewat `Until.findObject` tepat sebelum diklik, menghindari `StaleObjectException` saat transisi navigasi mengganti UI. Baseline Profile yang terpasang tetap berasal dari generate terakhir yang sukses.

## v9.1.0

Fase 2 Kalkulasa Hidup dan Halus: alur harian yang dipangkas.

### Fitur baru

- **Aksi cepat Beranda.** Mode Pro kini memiliki baris aksi Kasir, Stok, dan Keuangan di bawah sapaan, di samping tombol jual besar Mode Warung.
- **Chip nominal cepat di kasir.** Uang diterima memiliki chip 20 ribu, 50 ribu, dan 100 ribu selain tombol Uang pas.
- **Filter Stok.** Tab Produk kini dapat difilter Semua, Menipis, dan Arsip langsung di layar.
- **Pencarian menu Keuangan.** Kolom pencarian menyaring 28 pintu masuk berdasarkan label, dan header kelompok hanya tampil bila ada hasil.

## v9.0.0

Fase 1 Kalkulasa Hidup dan Halus: identitas visual dan koreografi motion.

### Fitur baru

- **Skeleton loading.** Daftar kini memakai baris placeholder berdenyut mengikuti tema (`KalkulasaSkeletonList`), statis saat reduced motion aktif.
- **Grafik tren dapat disentuh.** Ketuk kolom untuk memilih hari, kolom terpilih disorot, dan ringkasan hari terpilih tampil di bawah grafik sekaligus menjadi deskripsi TalkBack-nya.
- **Donut beranimasi.** Komposisi pengeluaran menyapu masuk saat periode berubah, langsung tampil penuh dalam reduced motion.

### Peningkatan

- **Angka tabular di semua gaya teks.** Nominal dan hitungan tidak lagi bergoyang lebarnya saat berubah.
- **State bersama di Beranda dan Riwayat.** Error Beranda memakai `KalkulasaErrorState`, chips memakai komponen katalog, dan loading awal riwayat memakai skeleton.
- **Bar chart Laporan dapat disentuh** dengan ringkasan nilai titik terpilih.
- **Empty state berilustrasi cincin konsentris** dari warna tema.

## v8.4.0

Penutup rangkaian Kalkulasa Hidup: detail produk, undo, migrasi field, dan screenshot test.

### Fitur baru

- **Detail produk sebagai bottom sheet.** Ketuk produk di Stok kini membuka sheet berisi stok, stok minimum, harga beli/jual/grosir, dan barcode, dengan aksi Ubah, Stok masuk, dan Arsipkan/Kembalikan.
- **Undo arsip produk.** Mengarsipkan atau mengembalikan produk menampilkan snackbar dengan aksi Urungkan yang mengembalikan status semula.
- **Screenshot test komponen.** Roborazzi merekam StatCard terang/gelap dan susunan field bersama sebagai PNG referensi di `src/test/screenshots`, diverifikasi pada setiap unit test. Test memakai Application stub agar SQLCipher produksi tidak termuat di JVM.
- **Baseline Profile digenerate ulang lewat Gradle Managed Device**: 2.464 KB termasuk kode detail produk dan field bersama terbaru.

### Peningkatan

- **AmountField bermigrasi lebih luas.** Field harga beli, harga jual, dan harga grosir pada dialog produk kini memakai komponen bersama yang sama seperti Keuangan, Piutang, dan Hutang.

## v8.3.0

Fase penutup Kalkulasa Hidup: test alur lengkap dan generate profil yang dapat direproduksi.

### Peningkatan

- **Smoke test kini mencakup alur Keuangan.** Dari beranda, test membuka tab Keuangan, menggulir grid menu berkelompok, membuka Piutang pelanggan, dan membuktikan layar Piutang tampil. Total kini delapan instrumented test.
- **Generate Baseline Profile memakai Gradle Managed Device.** Modul baselineprofile kini memakai perangkat terkelola pixel6Api35 (allDevices.register AGP 8.13) dan tidak lagi bergantung pada emulator yang sedang berjalan di host.
- **Baseline Profile digenerate ulang.** Profil terbaru 2.473 KB (23.933 baris) mencakup kode startup, pencarian kasir, dan journey semua tab, lalu terpasang di APK release.

## v8.2.0

Fase 3 Kalkulasa Hidup: grafik laporan dan migrasi field bersama.

### Fitur baru

- **Grafik tren omzet di Laporan.** Periode laporan kini menampilkan bar chart harian beranimasi berdasarkan data periode yang dipilih, dengan deskripsi total untuk TalkBack.
- **Donut komposisi pengeluaran di Neraca.** Tab Kategori kini membuka dengan diagram donut dan legenda persen sebelum daftar rincian.
- **Field nominal bersama di Piutang dan Hutang.** Tambah dan bayar piutang/hutang memakai `AmountField` yang sama seperti Keuangan.

### Peningkatan

- **Pencarian Stok memakai SearchField bersama** dengan ikon pencarian bawaan.
- **Chip periode dan state laporan memakai komponen katalog.** Laporan dan riwayat penjualan kini konsisten memakai `KalkulasaChipRow`, `KalkulasaFilterChip`, `KalkulasaLoadingState`, dan `KalkulasaErrorState`.
- **Repository tren harian untuk periode arbitrary.** `dailyPointsBetween` melayani Laporan untuk semua periode, termasuk bulan ini.

## v8.1.0

Fase 2 Kalkulasa Hidup: kasir compact dan pengelompokan Keuangan.

### Peningkatan

- **Kasir compact kini satu layar penuh untuk produk.** Grid produk mengambil seluruh tinggi layar dan keranjang dipindah ke ringkasan total lengket di bawah, yang membuka pembayaran sebagai bottom sheet. Baris ringkasan dapat diketuk untuk membuka lembar yang sama.
- **Ambang dua panel diselaraskan ke 600dp.** Layar selebar 600dp atau lebih memakai dua panel permanen, sama dengan ambang navigation rail.
- **Hub Keuangan berkelompok.** 28 pintu masuk kini terbagi ke dalam Operasional, Orang, Mitra, dan Lanjutan dengan header seksi, dan kartu menunya memakai komponen bersama.
- **Lembar pembayaran menutup sendiri setelah tersimpan.** Setelah penjualan berhasil, bottom sheet kasir tertutup dan dialog struk tampil.

## v8.0.0

Fase 1 Kalkulasa Hidup: katalog komponen bersama dan sistem motion.

### Fitur baru

- **Komponen bersama baru.** `KalkulasaCard`, `KalkulasaListRow`, `AmountField` (prefix Rp dan filter digit bawaan), `SearchField`, `KalkulasaFilterChip`, `KalkulasaChipRow`, `KalkulasaLoadingState`, dan `KalkulasaErrorState` kini tersedia di package component dan dipakai layar Keuangan, Kasir, dan Riwayat Penjualan.
- **Empty state berilustrasi cincin.** Lingkaran halo ikon kini disertai dua cincin konsentris dari warna tema.
- **Transisi navigasi sadar arah.** Perpindahan antar tab mengikuti urutan tujuan (maju dari kanan, mundur dari kiri) pada enter dan pop, tetap dilewati saat reduced motion aktif.
- **Animasi item daftar.** Grid produk kasir dan daftar riwayat penjualan menganimasikan penempatan item saat hasil berubah.
- **Haptic kasir.** Menambahkan produk memicu haptic ringan, dan dialog struk menampilkan centang sukses yang membesar dengan spring.

### Peningkatan

- **Grafik tren dapat disentuh dan beranimasi.** Batang tumbuh saat data berubah, kolom terpilih disorot warna sekunder, ketuk kolom memperbarui ringkasan hari terpilih, dan deskripsi TalkBack mengikuti pilihan. Reduced motion menampilkan grafik penuh seketika.
- **FAB Keuangan menyusut saat digulir.** Tombol tambah pengeluaran menjadi ikon ringkas setelah daftar bergerak dan membesar kembali di atas.
- **Riwayat penjualan memakai state bersama.** Chips periode, loading, dan error kini memakai komponen katalog yang sama dengan layar lain.

## v7.14.0

Penyempurnaan toolchain Kalkulasa Halus.

### Peningkatan

- **Android Gradle Plugin 8.13.2.** Naik dari 8.7.3 ke jalur stabil terakhir 8.x, dengan dukungan resmi compile SDK 36 sehingga bypass `suppressUnsupportedCompileSdk` tidak lagi diperlukan dan sudah dihapus.
- **Gradle wrapper 8.13.** Naik dari 8.9 ke 8.13 agar sesuai dengan AGP baru.
- **Benchmark/Macrobenchmark 1.3.4.** Plugin baselineprofile dan library macrobenchmark naik satu patch dari 1.3.3.
- **README** kini menyatakan kebutuhan Android SDK API 36 untuk build dari source.

## v7.13.0

Penyempurnaan target platform Kalkulasa Halus.

### Peningkatan

- **Target Android 16 (API 36).** Compile SDK dan target SDK kini 36 di modul app dan baselineprofile, dengan build-tools 36.0.0. Peringatan lint `OldTargetApi` hilang.
- **CI dan release memasang SDK 36.** Workflow memasang platform-tools, platform android-36, dan build-tools 36.0.0 sebelum build, sehingga kenaikan ini konsisten di mana pun dibangun.
- **Baseline Profile tetap terkirim** dan library native terverifikasi selaras halaman 16KB pada APK target 36.

## v7.12.0

Penyempurnaan build dan profil Kalkulasa Halus.

### Peningkatan

- **Dependensi test masuk katalog versi.** Empat dependensi androidTest yang masih string literal kini memakai `libs.versions.toml`, sekaligus naik ke versi stabil terbaru: ext-junit 1.3.0, runner 1.7.0, dan espresso-core 3.7.0.
- **Modul baselineprofile memakai katalog yang sama** untuk runner dan ext-junit.
- **Split bahasa bundle dimatikan.** Konfigurasi bundle menonaktifkan pemisahan per bahasa karena pergantian bahasa dilakukan saat runtime dan distribusi memakai satu APK.

## v7.11.0

Penyempurnaan streaming backup dan i18n Kalkulasa Halus.

### Peningkatan

- **Backup kini diekspor secara streaming.** JSON ditulis per tabel langsung ke stream tujuan (MediaStore Download atau file aplikasi), tanpa membangun seluruh JSONObject dan String backup di memori. Format file tidak berubah dan tetap dapat dipulihkan versi lama.
- **Backup gagal kini bersih.** Bila ekspor gagal di tengah, entri MediaStore yang tertunda dihapus dan pengguna menerima pesan error, bukan file terpotong.
- **Sisa string berhitung menjadi plurals.** Label poin dan kunjungan pelanggan, transaksi terakhir dimuat, baris impor dilewati, frekuensi pemasok, dan bulan lalu kini memakai `<plurals>`. Warning lint `PluralsCandidate` turun dari 12 menjadi 0.
- **Round-trip backup teruji instrumented.** Test emulator mengekspor database terisi lewat stream lalu memulihkannya ke database baru dan memeriksa isinya.

## v7.10.0

Penyempurnaan i18n, ikon launcher, dan jalur cold start Kalkulasa Halus.

### Peningkatan

- **String berhitung kini plurals.** Stok menipis pada widget, hari sejak backup terakhir, hasil opname, dan impor (pratinjau serta selesai) memakai `<plurals>` dengan bentuk tunggal English yang benar ("1 product", "1 day"). Peringatan lint `PluralsCandidate` turun dari 22 menjadi 12.
- **Ikon launcher di bucket yang benar.** Foreground dan monochrome 432px dipindah dari `drawable` polos ke `drawable-xxxhdpi` sesuai spesifikasi adaptive icon. Warning `IconLocation` hilang dari lint.
- **Cold start root diparalelkan.** Pembacaan profil usaha dan status PIN kini berjalan bersamaan, memperpendek waktu layar splash.
- **Pengaturan Beranda dibaca sekali.** Refresh Beranda membaca mode warung dan pilihan widget dalam satu snapshot DataStore, bukan dua kali baca.

## v7.9.0

Penyempurnaan thread kerja dan kebersihan resource Kalkulasa Halus.

### Peningkatan

- **Ekspor CSV DataTools keluar dari main thread.** Pembuatan CSV kini di dispatcher Default dan penulisan file di dispatcher IO, sehingga ekspor katalog besar tidak lagi membekukan UI.
- **Resource tak terpakai dihapus.** 31 string dan 2 warna yang dilaporkan lint tidak lagi dipakai dihapus dari kedua bahasa dan colors.xml.
- **Test instrumented pembayaran piutang dan hutang.** Piutang: pembayaran sebagian tercatat, kelebihan bayar ditolak tanpa mengubah saldo, dan pelunasan menutup penuh. Hutang: kelebihan bayar ditolak tanpa baris riwayat, pembayaran sah menulis baris `payable_payment`.
- **Total kini enam test instrumented**, mencakup migrasi, pencarian transaksi, penjualan-pembatalan, pembayaran, dan smoke UI.

## v7.8.0

Penyempurnaan pengujian dan aksesibilitas Kalkulasa Halus.

### Fitur baru

- **Shortcut Keuangan.** Pintasan launcher dan deep link `kalkulasa://finance` kini membuka tab Keuangan, melengkapi Kasir, Stok, dan Laporan.
- **Grafik tren terbaca TalkBack.** Canvas tren memiliki content description berisi total omzet 7 hari dalam format rupiah.

### Peningkatan pengujian

- **Integration test penjualan dan pembatalan.** Test instrumented emulator menjalankan recordSale dengan voucher dan deposit asli, lalu membuktikan pembatalan memulihkan stok, kuota voucher, deposit pelanggan, dan menandai transaksi batal.
- **Empat test instrumented kini hijau di dua emulator**: migrasi skema, pencarian transaksi, penjualan-pembatalan, dan smoke UI.
- **Baseline Profile digenerate ulang**: 2.492 KB termasuk jalur grafik Beranda terbaru.
- **Library native terverifikasi selaras 16KB.** Seluruh 12 file `.so` pada APK release lolos pemeriksaan alignment halaman 16KB untuk perangkat Android 15.

## v7.7.0

Penyempurnaan semantika pencarian Kalkulasa Halus.

### Peningkatan

- **Hasil pencarian kasir digabung dari dua sumber.** FTS hanya cocok awalan token, sehingga hasil pencarian kini merupakan gabungan hasil FTS dan pencarian substring SQL tanpa duplikasi, tetap tersemat di depan. Filter memori lama hanya menjadi jalan terakhir dan juga menjangkau barcode sebagian.
- **Aturan pencarian kasir teruji unit.** Penggabungan, deduplikasi, urutan, batas hasil, dan fallback dipindah ke `CashierSearchUseCase` dengan lima unit test.
- **Pencarian transaksi global kini SQL terbatas.** Pencarian di DataTools tidak lagi memuat 500 transaksi terakhir ke memori pada setiap query; DAO mencari berdasarkan ID atau metode bayar langsung di database dengan batas 20.
- **Test instrumented pencarian transaksi.** Query baru dicakup test di emulator untuk metode bayar, potongan ID, urutan terbaru, dan batas limit.
- **Baseline Profile digenerate ulang** dengan mengetik di pencarian kasir. Profil terbaru 2.506 KB terpasang di APK release.

## v7.6.0

Penyempurnaan pencarian kasir dan pengujian UI Kalkulasa Halus.

### Peningkatan

- **Pencarian produk kasir memakai FTS.** Query yang diketik kini melewati indeks FTS `product_fts` dengan debounce 150ms, bukan menyaring seluruh katalog aktif di memori pada setiap ketikan. Hasil tetap mengutamakan produk tersemat, dan bila FTS kosong pencarian substring lama menjadi fallback.
- **Smoke test UI pertama.** Test instrumented Compose meluncurkan MainActivity dan membuktikan aplikasi mencapai onboarding atau beranda, lalu tab Kasir terbuka. Test kedua katalog kini hijau di emulator.
- **Baseline Profile digenerate ulang.** Profil terbaru 2.481 KB mencakup perubahan pencarian kasir dan terpasang di APK release.

### Catatan pengujian

Smoke test menerima dua keadaan awal emulator: onboarding baru (tombol Mulai ada di bawah lipatan form) atau beranda yang sudah berisi profil. Keduanya kini lulus di dua emulator API 35.

## v7.5.0

Penyempurnaan pengukuran dan kontrol Kalkulasa Halus.

### Fitur baru

- **Sakelar buka kunci biometrik.** Di Pengaturan Keamanan, pengguna dapat mematikan tawaran sidik jari/wajah di layar PIN. PIN tetap menjadi cara masuk utama.
- **Journey Baseline Profile diperluas.** Generator kini mengunjungi semua tab (Kasir, Stok, Keuangan, Laporan, Beranda), bukan hanya startup dan Kasir.
- **Benchmark startup terukur.** Kelas `StartupBenchmarks` (Macrobenchmark, cold start, 5 iterasi) kini tersedia untuk pengukuran berulang di perangkat fisik.
- **CI mengompilasi modul baselineprofile.** Perubahan pada generator dan benchmark terdeteksi lebih awal.

### Peningkatan

- **Fully drawn Beranda dilaporkan.** `ReportDrawnWhen` menandai Beranda selesai dimuat setelah query awal selesai, sehingga profil dan metrik startup mencakup jalur async tersebut.
- **Posisi gulir riwayat bertahan.** Refresh saat resume tidak lagi me-reset posisi; awal daftar hanya dipakai saat periode diganti.
- **Tipografi layar kini konsisten.** FontSize inline terakhir pada tombol bayar kasir dan label grafik digantikan gaya tema.

## v7.4.0

Penyempurnaan arsitektur Kalkulasa Halus: navigasi bertipe, Baseline Profile, dan perbaikan FTS instalasi baru.

### Fitur baru

- **Navigasi type-safe untuk semua rute.** Seluruh 44 tujuan kini memakai objek dan kelas data `@Serializable` (`navigate(HomeRoute)`, `composable<CashierRoute>`), menggantikan konstanta string. Detail pemasok memakai `SupplierDetailRoute(supplier)`.
- **Baseline Profile resmi.** Modul `:baselineprofile` dengan Macrobenchmark mengenerate profil startup dari perjalanan nyata (buka aplikasi, onboarding, Beranda, Kasir). Profil 1.810 KB kini terpasang di APK release sebagai `assets/dexopt/baseline.prof`.
- **ProfileInstaller di aplikasi.** Profil terpasang otomatis pada perangkat pengguna tanpa pencarian manual.

### Perbaikan

- **FTS kini ada di instalasi baru.** Tabel virtual `product_fts` dan `customer_fts` sebelumnya hanya dibuat oleh migrasi 20 ke 21, sehingga instalasi baru v21 tidak memilikinya dan pencarian hanya berjalan lewat fallback. Callback `FTS_CALLBACK` kini memastikan tabel dan trigger ada pada setiap pembukaan database, termasuk memperbaiki database lama.
- **Root state tanpa string rute.** `RootState.Ready` membawa `needsOnboarding` boolean; NavHost memilih start destination bertipe yang sesuai.
- **Instrumented test migrasi kini benar-benar hijau di emulator**, termasuk pemeriksaan enam trigger FTS.

## v7.3.0

Penyempurnaan lanjutan Kalkulasa Halus: hub keuangan, paging, widget live, dan locale.

### Fitur baru

- **Menu Keuangan kini grid dua kolom.** Dua puluh delapan pintu masuk dikelompokkan sebagai kartu berikon yang ringkas, bukan tombol teks yang menumpuk di dalam kartu saldo.
- **Riwayat penjualan memakai Paging 3.** Halaman 30 transaksi dimuat bertahap dari Room, dengan status loading, error, dan retry untuk muat awal maupun halaman berikut.
- **Widget berdata live.** Widget beranda menampilkan omzet hari ini dan jumlah stok menipis dari cache yang diperbarui setiap Beranda refresh.
- **Deep link reaktif.** Shortcut dan widget yang diketuk saat aplikasi sudah berjalan atau masih terkunci kini langsung membuka tab tujuan yang benar.
- **Tanggal mengikuti bahasa aplikasi.** Nama bulan dan angka desimal memakai locale pengaturan; format rupiah tetap IDR.

### Peningkatan

- **Kartu saldo hanya berisi saldo dan aksi modal.** Riwayat keuangan langsung terlihat di bawah menu tanpa menggulir melewati puluhan tombol.
- **Total omzet periode dihitung database.** Total riwayat tidak lagi bergantung pada halaman yang sudah dimuat.
- **Widget diperbarui seketika.** Setiap refresh Beranda mengirim pembaruan ke widget yang terpasang.

## v7.2.0

Penyempurnaan Kalkulasa Halus: sisa konsistensi, adaptivitas, dan keamanan buka kunci.

### Fitur baru

- **Buka kunci biometrik.** Pada layar PIN, tombol biometrik muncul bila perangkat mendukung sidik jari atau wajah yang terdaftar. PIN tetap menjadi cadangan dan tidak berubah.
- **Navigasi adaptif.** Layar selebar 600dp atau lebih memakai navigation rail di sisi kiri; ponsel tetap memakai navigation bar bawah.
- **Logika pengingat backup teruji.** Perhitungan umur backup dipindah ke domain dan dicakup unit test.

### Peningkatan

- **Panah back standar di semua layar.** Dua belas layar tersisa yang sebelumnya memakai tombol teks kini memakai panah yang sama.
- **Chip widget Beranda berlabel resmi.** Label ringkasan, kesehatan, tren, terlaris, dan target kini memakai string resource dan dapat digeser bila sempit.
- **Data pengaturan dibaca langsung saat refresh Beranda.** Menghindari nilai awal yang basi pada cold start pertama.
- **Daftar shift dan keuangan pro kini lazy.** Baris dimuat bergunci saat tampil, bukan dirender sekaligus.
- **Argumen detail pemasok bertipe.** Navigasi memakai `navArgument` StringType, bukan encoding manual.
- **Target sentuh tombol pin produk 48dp.** Mengikuti standar aksesibilitas.
- **Komponen bersama memakai token spasasi.** Override bobot font yang berlebih dihapus.

## v7.1.0

Fase lanjutan Kalkulasa Halus: motion, performa, alur, native, dan aksesibilitas.

### Fitur baru

- **Motion terpusat.** Token durasi dan easing di `KalkulasaMotion`, transisi slide dan fade antar layar, animasi nilai pada kartu statistik, animasi kembalian di kasir, dan umpan balik tekan pada kartu produk.
- **Hormati reduced motion.** Semua animasi dilewati saat pengguna mematikan animasi sistem.
- **App shortcut.** Pintasan Kasir, Stok, dan Laporan dari launcher.
- **Deep link `kalkulasa://`.** Membuka tab kasir, stok, atau laporan langsung, termasuk setelah kunci PIN dibuka.
- **Widget aksi cepat.** Tombol Kasir dan Stok langsung di widget beranda.
- **Pengingat backup di beranda.** Muncul saat data belum pernah di-backup atau sudah lebih dari tujuh hari.
- **Predictive back.** Navigasi back mengikuti gestur sistem di Android 13 ke atas.

### Peningkatan

- **Refresh beranda tidak lagi menumpuk.** Hanya satu refresh aktif, dan hanya widget yang tampil yang dimuat.
- **Grafik tren lebih ringan.** Pengukuran teks dan nilai maksimum di-cache per data.
- **Chip widget berfungsi penuh.** Health, tren, dan produk terlaris kini benar-benar mengikuti pilihan chip.
- **Panah back standar di 25 layar**, menggantikan tombol teks "Kembali".
- **Splash tanpa layar loading kedua.** Splash menunggu status akar selesai dibaca.

### Aksesibilitas

- Label ikon kasbon dan panah tanggal karyawan kini dibacakan.
- Label ubah dan hapus kategori diperbaiki.

## v7.0.0

Fase 1 dari Kalkulasa Halus: design system.

### Peningkatan

- **Warna semantik kini sadar tema gelap.** Sukses, rugi, dan amber dibaca dari extended color scheme, sehingga 15 layar otomatis menyesuaikan mode gelap tanpa nilai warna mentah.
- **Skala bentuk terpusat.** Kartu, chip, dan sheet memakai `KalkulasaShapes` lewat `MaterialTheme.shapes`.
- **Skala spasasi tersedia.** Token `KalkulasaSpacing` untuk padding dan jarak yang konsisten.
- **Tipografi lengkap.** Seluruh gaya Material 3 kini didefinisikan, bukan hanya tujuh.
- **Layar loading mengikuti tema.** Latar teal statis diganti warna tema sehingga tidak menyilaukan di mode gelap.
- **Halo ikon empty state memakai warna primer tema** dengan alfa, bukan hex hardcode.

## v6.5.0

Fase 6 sekaligus fase terakhir dari Kalkulasa Stabilitas: UX dan bilingual.

### Peningkatan

- **Label PDF laporan kini mengikuti bahasa aplikasi.** Seluruh judul, baris laba rugi, produk terlaris, dan catatan kaki memakai string resource, sehingga ekspor PDF berganti Bahasa Indonesia atau English sesuai pengaturan.
- **Dua label UI terakhir kini memakai string resource.** Label sisa pada pembayaran batch dan label hadir pada peringkat karyawan kini diterjemahkan.
- **Format angka PDF mengikuti locale perangkat.** Persentase margin memakai locale saat ini, bukan locale tetap.

### Catatan

Dengan rilis ini, seluruh fase Kalkulasa Stabilitas selesai. Fitur pencarian FTS, test instrumented, penguatan keamanan, pendalaman fitur, dan dukungan dua bahasa kini aktif bersamaan.

## v6.4.0

Fase 5 dari Kalkulasa Stabilitas: pendalaman fitur yang sudah ada.

### Perbaikan

- **Pembatalan transaksi kini memulihkan kuota voucher.** Pemakaian voucher yang terkait transaksi ditandai hapus dan jumlah terpakai dikurangi, sehingga kuota tidak hilang.
- **Pembatalan kini mengembalikan deposit.** Deposit yang terpakai pada transaksi dikreditkan kembali ke pelanggan bersangkutan.
- **Validasi pembayaran terpisah.** Nominal pembayaran kedua wajib lebih dari nol dan tidak melebihi total transaksi. Pesan kesalahan khusus ditampilkan di kasir.
- **Validasi deposit di kasir.** Deposit hanya dapat dipakai untuk transaksi bertanda pelanggan dan tidak boleh melebihi total.
- **Daftar kedaluwarsa tidak lagi menampilkan batch habis.** Batch dengan stok nol disembunyikan dan jumlah yang ditampilkan dibatasi oleh stok produk saat ini.

## v6.3.0

Fase 4 dari Kalkulasa Stabilitas: penguatan keamanan.

### Peningkatan

- **PIN karyawan memakai PBKDF2 salted** dengan 120.000 iterasi, menggantikan SHA-256 tanpa salt. PIN lama masih diverifikasi sebagai fallback.
- **FileProvider dibatasi** hanya ke folder `cache/exports`, bukan seluruh direktori internal aplikasi.
- Verifikasi PIN tetap berjalan di dispatcher CPU agar tidak mem-blok UI.

### Catatan

Opsi enkripsi backup tidak masuk rilis ini karena akan mengubah format backup dan alur restore lintas perangkat. Backup tetap plaintext dan sebaiknya disimpan di tempat privat.

## v6.2.0

Fase 3 dari Kalkulasa Stabilitas: instrumented test dan ketahanan error.

### Fitur baru

- **Instrumented test pertama.** Tes Android untuk memverifikasi skema database versi 21 dan keberadaan seluruh tabel termasuk tabel FTS setelah migrasi.
- **Dependency test instrumented** ditambahkan: JUnit4_ext, runner, Room testing, dan Espresso.

### Peningkatan

- Build CI kini juga mengompilasi APK androidTest, sehingga perubahan skema dan migrasi lebih awal terdeteksi.

## v6.1.0

Fase 2 dari Kalkulasa Stabilitas: pencarian FTS dan fondasi performa.

### Fitur baru

- **Pencarian FTS penuh.** Tabel virtual `product_fts` dan `customer_fts` dengan trigger otomatis saat data ditambah, diubah, atau dihapus. Pencarian global memakai indeks FTS dengan fallback ke pencarian lama.

### Peningkatan

- Query FTS dilewati dari verifikasi skema Room karena tabel virtual dibuat melalui migrasi SQL.
- Migrasi database otomatis v20 ke v21 tanpa menghapus data lama.

## v6.0.0

Audit mendalam dan perbaikan anomali pada fitur yang sudah ada.

### Perbaikan HIGH

- **Total penjualan kini sama dengan uang yang diterima.** Harga grosir dan diskon per item ikut dihitung saat menyimpan transaksi, bukan hanya di tampilan kasir.
- **Arus kas piutang memakai jumlah yang benar-benar dibayar** pada periode pembayaran, bukan nominal tagihan saat transaksi.
- **Penggajian batch memakai kasbon nyata** per karyawan dan periode, bukan potongan fiktif 20 persen; kasbon di luar periode tidak ikut terpakai.
- **Voucher divalidasi penuh** di dalam transaksi: masa berlaku, minimal belanja, dan kuota. Pemakaiannya juga tercatat di riwayat.
- **Backup kosong ditolak.** File dengan semua tabel inti kosong tidak lagi menghapus seluruh data.

### Perbaikan lain

- Pembatalan transaksi perlu diperbaiki lebih lanjut untuk mengembalikan kuota voucher dan deposit; ini tercatat sebagai lanjutan.

## v5.7.0

Rilis penutup utang teknis: widget, dashboard yang bisa diatur, dan perbaikan aksesibilitas.

### Fitur baru

- **Widget layar utama.** Pintasan Kalkulasa di home screen yang membuka aplikasi dengan satu ketuk.
- **Dashboard customizable.** Pilih widget mana yang tampil di Beranda: statistik, skor kesehatan, tren, produk terlaris, atau target.

### Peningkatan

- **Aksesibilitas.** Tombol ikon pada keranjang dan kategori kini memiliki content description yang dibaca TalkBack.

### Catatan

Pencarian FTS penuh belum masuk. Pencarian global yang ada masih memakai pencarian LIKE pada tabel yang sudah diindeks, dan tetap berfungsi untuk katalog warung.

## v5.6.0

Tambahan karyawan: potongan kasbon bercicilan dan penggajian batch.

### Fitur baru

- **Potongan kasbon terkendali.** Potongan kasbon tidak pernah melebihi sisa upah yang belum dibayar pada periode berjalan.
- **Penggajian batch.** Lihat upah, potongan kasbon, dan gaji bersih semua karyawan aktif dalam satu layar, lalu bayar semuanya sekaligus.

### Peningkatan

- **Aturan kasbon dan payroll teruji.** `KasbonPayrollUseCase` memuat perhitungan potongan dan total gaji sebagai Kotlin murni dengan tes unit.

## v5.5.0

Tambahan keuangan: multi-kas dan ringkasan budget tahunan.

### Fitur baru

- **Multi-kas.** Buat beberapa akun kas dengan nama dan saldo awal masing-masing, lalu lihat daftarnya.
- **Ringkasan budget tahunan.** Agregat budget bulanan per tahun untuk melihat total anggaran yang ditetapkan.

### Peningkatan

- **Aturan budget tahunan teruji.** `BudgetTahunanUseCase` mengelompokkan anggaran per tahun dan menghitung sisa sebagai Kotlin murni dengan tes unit.
- **Backup format v20** mencakup akun kas. Backup lama tetap bisa dipulihkan.
- **Migrasi database otomatis v19 ke v20** tanpa menghapus data lama.

## v5.4.0

Tambahan gudang: saran restok lead time, konversi satuan, dan transfer antar lokasi.

### Fitur baru

- **Saran restok lead time.** Jumlah pesan ulang dihitung dari penjualan harian rata-rata dikali waktu tunggu pemasok ditambah stok minimum, untuk produk yang stoknya menipis.
- **Konversi satuan.** Hitung jumlah pcs dari dus dan sebaliknya, dengan tampilan gabungan dus dan pcs.
- **Transfer antar lokasi.** Pindahkan produk dari satu lokasi ke lokasi lain dengan catatan pergerakan.

### Peningkatan

- **Aturan konversi teruji.** `KonversiSatuanUseCase` memuat konversi dua arah dan format tampilan sebagai Kotlin murni dengan tes unit.

## v5.3.0

Tambahan kasir: voucher khusus pelanggan dan diskon per item.

### Fitur baru

- **Voucher per pelanggan.** Voucher dengan cakupan PELANGGAN hanya berlaku saat nama pelanggan yang diisi cocok dengan pemilik voucher; voucher GLOBAL tetap berlaku untuk semua transaksi.
- **Diskon per item.** Setiap baris keranjang bisa diberi diskon rupiah tersendiri. Diskon per item mengurangi total baris sebelum diskon transaksi dihitung, dan tersimpan per item penjualan.

## v5.2.0

Tambahan keuangan akhir: bayar hutang batch dan laporan PPN.

### Fitur baru

- **Bayar hutang batch.** Pilih beberapa tagihan pemasok sekaligus, isi porsi pembayaran masing-masing, lalu bayar dalam satu transaksi.
- **Laporan PPN.** Hitung PPN keluaran 11% dari total yang belum termasuk pajak.

### Peningkatan

- **Aturan pajak dan batch teruji.** `PpnBatchUseCase` memuat perhitungan PPN dan validasi porsi pembayaran sebagai Kotlin murni dengan tes unit.

## v5.1.0

Tambahan karyawan: peran, PIN per karyawan, shift, dan lembur.

### Fitur baru

- **Peran karyawan.** Setiap karyawan memiliki peran Kasir atau Manajer sebagai dasar pembedaan akses.
- **PIN per karyawan.** Atur PIN enam digit untuk karyawan; verifikasi berjalan di dispatcher CPU agar tidak mem-blok UI.
- **Shift kerja.** Buat shift dengan jam mulai dan selesai dalam menit.
- **Lembur.** Catat menit lembur dan upah lembur dihitung proporsional dari upah harian delapan jam.

### Peningkatan

- **Aturan shift teruji.** `ShiftUseCase` memuat perhitungan menit lembur dan upah lembur sebagai Kotlin murni dengan tes unit.
- **Backup format v19** mencakup PIN karyawan, shift, lembur, dan peran. Backup lama tetap bisa dipulihkan.
- **Migrasi database otomatis v18 ke v19** tanpa menghapus data lama.

## v5.0.0

Rilis penutup UMKM Pro Suite: backup otomatis harian dan jual cepat dari produk favorit.

### Fitur baru

- **Auto-backup harian.** Sekali sehari aplikasi menyimpan backup JSON ke folder aplikasi secara otomatis saat Pengaturan dibuka. Tidak menggantikan backup manual, melainkan lapisan pengaman tambahan.
- **Jual cepat.** Produk favorit muncul sebagai pintasan di kasir; satu ketuk langsung menambahkannya ke keranjang.

### Catatan

Widget layar utama, dashboard customizable, audit aksesibilitas penuh, pencarian FTS, PIN per karyawan, shift, lembur, dan beberapa fitur lanjutan lainnya tetap menjadi utang teknis dan belum masuk rilis ini.

## v4.9.0

Tambahan CRM: broadcast WhatsApp, segmentasi pelanggan, dan kode kartu member.

### Fitur baru

- **Segmentasi pelanggan.** Filter berdasarkan tag dan minimal total belanja untuk memilih penerima pesan.
- **Broadcast WhatsApp.** Pilih beberapa pelanggan sekaligus dan kirim satu pesan yang dipersonalisasi dengan nama masing-masing.
- **Kode kartu member.** ID member unik berprefix KLK-MEMBER untuk setiap pelanggan, ditampilkan bersama tier.

### Peningkatan

- **Aturan segmentasi teruji.** `SegmentasiUseCase` memuat pencocokan tag dan minimal belanja sebagai Kotlin murni dengan tes unit.

## v4.8.0

Tambahan keuangan: laporan arus kas periode dan umur hutang usaha.

### Fitur baru

- **Arus kas periode.** Ringkasan kas masuk dari penjualan, piutang, dan modal, serta kas keluar dari pembelian, pengeluaran, prive, hutang, dan kasbon, untuk hari ini, 7 hari, 30 hari, atau bulan ini.
- **Umur hutang usaha.** Hutang pemasok belum lunas dikelompokkan menjadi belum jatuh tempo, 1-30 hari, 31-60 hari, dan lebih dari 60 hari.

### Peningkatan

- **Aturan arus kas teruji.** `ArusKasUseCase` merangkum seluruh komponen kas sebagai Kotlin murni dengan tes unit.

## v4.7.0

Tambahan gudang: peringatan kedaluwarsa dan riwayat harga beli.

### Fitur baru

- **Peringatan kedaluwarsa.** Daftar batch dengan tanggal expiry dalam tujuh hari berikutnya beserta jumlah stoknya.
- **Riwayat harga beli.** Lihat perubahan harga satuan dari catatan stok masuk untuk setiap produk.

## v4.6.0

Tambahan kasir: pembayaran terpisah, pemakaian deposit, dan struk 58 mm.

### Fitur baru

- **Pembayaran terpisah.** Satu transaksi bisa memakai metode kedua dengan nominal tersendiri, misalnya tunai plus transfer.
- **Bayar pakai deposit.** Saldo deposit pelanggan bisa dipakai sebagai bagian dari pembayaran dan otomatis dipotong dari saldo.
- **Struk 58 mm.** Format teks lebar 32 karakter untuk printer thermal, dengan perataan nama toko dan rincian total.

### Peningkatan

- **Aturan struk teruji.** `Struk58UseCase` memuat lebar baris, perataan tengah, dan format rincian sebagai Kotlin murni dengan tes unit.

## v4.5.0

Fase 6 dan terakhir dari Kalkulasa UMKM Pro Suite: checklist harian buka dan tutup toko.

### Fitur baru

- **Checklist harian.** Buat tugas buka dan tutup toko, lalu centang statusnya setiap hari. Status tersimpan per tanggal sehingga progres harian tidak tercampur.

### Peningkatan

- **Backup format v18** mencakup item dan log checklist. Backup lama tetap bisa dipulihkan.
- **Migrasi database otomatis v17 ke v18** tanpa menghapus data lama.

### Catatan

Widget layar utama, auto-backup terjadwal, dashboard customizable, audit aksesibilitas penuh, dan pencarian FTS tidak masuk rilis ini dan tetap menjadi utang teknis.

## v4.4.0

Fase 5 dari Kalkulasa UMKM Pro Suite: CRM dengan skor RFM dan pengingat ulang tahun.

### Fitur baru

- **Skor RFM pelanggan.** Skor 1 sampai 5 dari jumlah kunjungan dan total belanja, diurutkan dari yang paling bernilai.
- **Pengingat ulang tahun.** Hitung hari menuju ulang tahun pelanggan dari tanggal lahir yang tersimpan.

### Peningkatan

- **Aturan CRM teruji.** `CrmUseCase` memuat perhitungan RFM dan hari ulang tahun sebagai Kotlin murni dengan tes unit.
- **Backup format v17** mencakup tanggal lahir pelanggan. Backup lama tetap bisa dipulihkan.
- **Migrasi database otomatis v16 ke v17** tanpa menghapus data lama.

## v4.3.0

Fase 4 dari Kalkulasa UMKM Pro Suite: ranking performa karyawan dan slip gaji digital.

### Fitur baru

- **Ranking karyawan.** Urutan karyawan bulan ini berdasarkan upah yang dibayarkan, jumlah hari hadir, dan skor performa 0 sampai 100.
- **Slip gaji digital.** Bagikan ringkasan upah, kasbon, lembur, dan jumlah yang dibayar lewat WhatsApp atau aplikasi lain.

### Peningkatan

- **Aturan karyawan pro teruji.** `KaryawanProUseCase` memuat perhitungan skor dan format slip gaji sebagai Kotlin murni dengan tes unit.

## v4.2.0

Fase 3 dari Kalkulasa UMKM Pro Suite: pengeluaran berulang dan bagi hasil.

### Fitur baru

- **Pengeluaran berulang.** Daftar biaya rutin dengan kategori, nominal, dan hari jatuh tempo tiap bulan. Satu ketuk menjalankannya sebagai pengeluaran nyata.
- **Bagi hasil.** Atur penerima dan persentase pembagian laba. Total bagian tidak pernah melebihi laba bersih.

### Peningkatan

- **Aturan keuangan pro teruji.** `KeuanganProUseCase` memuat penyesuaian tanggal bulan dan pembagian laba sebagai Kotlin murni dengan tes unit.
- **Backup format v16** mencakup pengeluaran berulang dan bagi hasil. Backup lama tetap bisa dipulihkan.
- **Migrasi database otomatis v15 ke v16** tanpa menghapus data lama.

## v4.1.0

Fase 2 dari Kalkulasa UMKM Pro Suite: pemasok dengan lead time, transfer stok, dan barcode internal.

### Fitur baru

- **Pemasok dan lead time.** Simpan nama pemasok, telepon, dan waktu tunggu pengiriman dalam hari. Lead time menjadi dasar saran restok yang lebih realistis.
- **Transfer stok.** Pindahkan produk antar lokasi atau rak dengan catatan pergerakan dan rincian item.
- **Barcode internal.** Hasilkan kode unik berprefix KLK untuk produk yang belum memiliki barcode, siap dibagikan atau dicetak.

### Peningkatan

- **Aturan gudang teruji.** `GudangUseCase` memuat saran restok berbasis lead time, format barcode, dan deteksi kedaluwarsa sebagai Kotlin murni dengan tes unit.
- **Backup format v15** mencakup pemasok, transfer, dan item transfer. Backup lama tetap bisa dipulihkan.
- **Migrasi database otomatis v14 ke v15** tanpa menghapus data lama.

## v4.0.0

Fase 1 dari Kalkulasa UMKM Pro Suite: preorder dan paket bundling di kasir.

### Fitur baru

- **Preorder.** Catat pesanan pelanggan sebelum stok tersedia, lalu tandai menjadi terjual atau dibatalkan dari satu layar. Total preorder dihitung otomatis dari produk dan quantity.
- **Paket bundling.** Buat paket beberapa produk dengan harga khusus. Harga paket dibatasi agar tidak melebihi total harga normal produk.
- **Aturan kasir pro teruji.** `PreorderBundlingUseCase` memuat validasi harga paket, pembayaran terpisah, dan diskon per baris sebagai Kotlin murni dengan tes unit.

### Peningkatan

- **Struktur kasir disiapkan** untuk pembayaran terpisah, pemakaian deposit, dan diskon per baris melalui kolom baru pada transaksi dan item penjualan.
- **Backup format v14** mencakup preorder, item preorder, paket, item paket, dan riwayat pemakaian voucher. Backup lama tetap bisa dipulihkan.
- **Migrasi database otomatis v13 ke v14** tanpa menghapus data lama.

## v3.5.0

Rilis optimalisasi untuk membuat aplikasi lebih ringan, cepat, dan lancar tanpa fitur baru.

### Peningkatan performa

- **Beranda tidak lagi menjalankan 58 query saat dibuka.** Duplikasi pemicu muat dihapus dan laporan bulan dihitung sekali, sehingga query turun drastis.
- **Saldo kas jadi satu query.** Delapan agregat terpisah digabung menjadi satu kueri dengan subquery skalar di SQLite.
- **Nilai persediaan tidak lagi memuat seluruh tabel produk ke memori.** Agregat `SUM` dilakukan langsung di SQL.
- **Laporan Keuangan lebih ringan.** Query paralel, tidak ada lagi pemanggilan `netCapital` yang duplikat, dan persediaan memakai hasil agregat yang sudah ada.
- **Kasir lebih responsif.** Satu observer produk dan satu observer pelanggan, pencarian keranjang memakai peta id, dan diskon member memakai daftar pelanggan yang sama.
- **Penjualan dan opname massal dibatch.** Puluhan hingga ratusan statement per transaksi dikurangi menjadi beberapa operasi massal.
- **Verifikasi PIN tidak lagi mem-blok main thread.** PBKDF2 dijalankan di dispatcher CPU.
- **Laporan dan riwayat tidak dimuat dua kali** saat layar pertama dibuka.
- **Pencarian global ada jeda 250 ms** sehingga tidak membaca data pada setiap ketukan.
- **Batas restore backup diturunkan ke 25 MB** dan file dengan ukuran tidak dikenal ditolak, mencegah kehabisan memori.

### Perbaikan

- Kunci `LazyColumn` ditambahkan pada produk terlaris.
- Rekap absensi mengelompokkan data per karyawan sekali, bukan filter berulang.

## v3.4.0

Fase 5 dan terakhir dari Kalkulasa Suite UMKM: ekspor data master dan pencarian global.

### Fitur baru

- **Ekspor data master ke CSV.** Unduh daftar produk, pelanggan, dan hutang usaha dalam format CSV yang siap dibuka di spreadsheet.
- **Pencarian global.** Cari produk berdasarkan nama atau barcode, dan transaksi berdasarkan ID atau metode bayar dari satu kolom.

### Peningkatan

- **CSV escape yang benar.** Setiap sel dibungkus tanda kutip dan tanda kutip dalam nilai diduplikasi, sehingga koma tidak merusak kolom.
- **File ekspor dibagikan lewat FileProvider** dengan izin baca sementara, tanpa izin penyimpanan permanen.

## v3.3.0

Fase 4 dari Kalkulasa Suite UMKM: catatan pelanggan, tag, dan kartu member digital.

### Fitur baru

- **Catatan dan tag pelanggan.** Simpan tag dan catatan bebas per pelanggan dari halaman khusus CRM.
- **Kartu member digital.** Bagikan ringkasan nama, poin, dan jumlah kunjungan pelanggan lewat WhatsApp atau aplikasi lain.

### Peningkatan

- **Backup format v13** mencakup catatan dan tag pelanggan. Backup lama tetap bisa dipulihkan.
- **Migrasi database otomatis v12 ke v13** tanpa menghapus data lama.

## v3.2.0

Fase 3 dari Kalkulasa Suite UMKM: budget bulanan dan rekonsiliasi kas harian.

### Fitur baru

- **Budget bulanan per kategori.** Atur anggaran untuk setiap kategori pengeluaran dan lihat progres pemakaiannya terhadap anggaran bulan berjalan.
- **Rekonsiliasi kas harian.** Catat jumlah kas fisik, bandingkan dengan saldo sistem, dan simpan selisihnya sebagai riwayat audit.

### Peningkatan

- **Aturan keuangan lanjutan teruji.** `KeuanganLanjutanUseCase` berisi logika persentase budget dan status selisih kas tanpa dependency Android.
- **Backup format v12** mencakup budget dan riwayat rekonsiliasi. Backup lama tetap bisa dipulihkan.
- **Migrasi database otomatis v11 ke v12** tanpa menghapus data lama.

## v3.1.0

Fase 2 dari Kalkulasa Suite UMKM: lokasi penyimpanan, konversi satuan, batch, dan tanggal kedaluwarsa.

### Fitur baru

- **Lokasi dan rak.** Setiap produk bisa diberi lokasi penyimpanan dari form stok.
- **Konversi satuan.** Produk bisa punya satuan konversi dan jumlah per konversi, misalnya 1 dus berisi 12 pcs.
- **Nomor batch.** Setiap stok masuk bisa dicatat dengan nomor batch untuk pelacakan.
- **Tanggal kedaluwarsa.** Stok masuk bisa menyimpan tanggal expiry dalam format yyyy-MM-dd dan ikut tercatat di riwayat pergerakan.

### Peningkatan

- **Backup format v11** mencakup lokasi, konversi satuan, batch, dan expiry. Backup lama tetap bisa dipulihkan.
- **Migrasi database otomatis v10 ke v11** tanpa menghapus data lama.

## v3.0.0

Fase 1 dari Kalkulasa Suite UMKM: kasir promosi, member, voucher, deposit, harga grosir, dan PPN.

### Fitur baru

- **Tier member otomatis.** Reguler, Silver, Gold, dan Platinum dari total belanja seumur hidup, dengan diskon 5%, 10%, dan 15% yang diterapkan otomatis saat nama pelanggan diisi.
- **Voucher dan kupon.** Kode, tipe nominal atau persen, minimal belanja, kuota, dan masa berlaku. Kode divalidasi dan kuota dipotong dalam transaksi penjualan yang sama.
- **Deposit pelanggan.** Catat uang muka, lihat saldo per pelanggan, dan pakai untuk pembayaran. Saldo dihitung dari seluruh deposit dikurangi pemakaian.
- **Harga grosir.** Produk bisa punya harga grosir dan minimal quantity. Harga efektif dipakai otomatis di keranjang saat quantity mencapai batas.
- **Produk favorit.** Tandai produk favorit dari form stok untuk pintasan penjualan.
- **PPN opsional.** Aktifkan PPN 11% dari Pengaturan kasir; nominal PPN dihitung setelah diskon dan tersimpan per transaksi.

### Peningkatan

- **Aturan promosi murni dan teruji.** `MemberUseCase`, `PromosiLanjutanUseCase`, dan `DepositUseCase` berisi logika tanpa Android, dengan tes unit untuk tier, voucher, grosir, PPN, dan deposit.
- **Backup format v10** mencakup voucher, deposit, dan kolom baru pada produk serta penjualan. Backup lama tetap bisa dipulihkan.
- **Migrasi database otomatis v9 ke v10** tanpa menghapus data lama.

## v2.8.0

Penutupan temuan audit yang tersisa, ditambah riwayat pembayaran dan laporan absensi.

### Fitur baru

- **Riwayat Pembayaran Hutang.** Setiap pembayaran pemasok tercatat otomatis; lihat daftar dan total pembayaran bulan ini dari halaman Hutang Usaha.
- **Laporan Absensi.** Rekap hari hadir dan total upah per karyawan untuk hari ini, 7 hari, 30 hari, atau bulan ini.

### Peningkatan

- **Laba per produk sekarang memperhitungkan diskon.** Diskon dialokasikan proporsional ke item dalam transaksi, sehingga "Produk paling menguntungkan" dan "Margin tertinggi" tidak lagi overstated.
- **Kasbon tidak dihitung dua kali.** Kasbon yang sudah dipotong saat penggajian ditandai terpakai dan tidak lagi tampil sebagai aset di Neraca.
- **Bayar gaji lebih aman.** Ada penanda in-flight dan penolakan di repository bila gaji periode tersebut sudah lunas, mencegah dobel pembayaran.
- **Skor kesehatan memakai satu definisi bulan berjalan**, sama seperti kartu omzet, Laporan, dan Wawasan.
- **Struk, pesan WhatsApp piutang, dan pesan saran restok mengikuti bahasa aplikasi.**
- **Pesan snackbar error tidak lagi menampilkan teks teknis** dari exception.
- **Impor CSV dibatasi maksimal 5 MB** untuk mencegah kehabisan memori.
- **Riwayat Aktivitas menampilkan label yang benar** untuk modal, absensi, kasbon, profil, target, dan pembayaran.
- **Umur piutang lebih jujur.** Piutang tanpa jatuh tempo selalu masuk "Belum jatuh tempo", dan keterlambatan satu jam sudah dihitung satu hari.

### Perbaikan

- **Wawasan pelanggan paling sering** kini dihitung dari transaksi bulan berjalan, bukan total seumur hidup.
- **Backup format v9** mencakup riwayat pembayaran dan status terpakai kasbon; backup lama tetap bisa dipulihkan.
- **Migrasi database otomatis v8 ke v9** tanpa menghapus data lama.

## v2.7.0

Konsistensi angka lintas modul, perbaikan poin dan backup, ditambah riwayat aktivitas, umur piutang, dan wawasan usaha.

### Fitur baru

- **Riwayat Aktivitas.** Linimasa 200 perubahan terakhir pada penjualan, produk, pelanggan, karyawan, pengeluaran, dan data lainnya.
- **Umur Piutang.** Ringkasan piutang belum lunas dalam empat kelompok: belum jatuh tempo, 1-30 hari, 31-60 hari, dan lebih dari 60 hari.
- **Wawasan Usaha.** Rata-rata nilai transaksi, jam dan hari paling ramai, pelanggan paling sering, serta produk dengan margin tertinggi untuk bulan berjalan.

### Peningkatan

- **Nilai persediaan kini satu definisi.** Laporan, Beranda, dan Neraca sama-sama mengecualikan produk terarsipkan.
- **Poin tidak hangus** ketika total diskon melebihi subtotal; jumlah poin yang benar-benar dipakai yang dikurangi.
- **Laporan Keuangan dan Riwayat Penjualan** kini menampilkan pesan error dan tombol Coba lagi saat query gagal.
- **Hapus PIN tetap menunggu verifikasi** sebelum dialog ditutup, dan hash PIN korup tidak lagi membuat aplikasi crash.
- **Backup v1 bisa dipulihkan kembali** setelah penyesuaian validasi tabel inti.
- **Opname massal hanya menampilkan produk aktif.**
- **Profit negatif berwarna merah** pada daftar produk paling menguntungkan.

### Perbaikan dokumentasi

- FAQ scan barcode dan bahasa tampilan kini sesuai dengan implementasi nyata.

## v2.6.0

Perbaikan ekspor dan keamanan hasil audit, ditambah scan barcode dan opname massal.

### Fitur baru

- **Scan barcode di kasir.** Ketik atau scan kode produk dari scanner keyboard, lalu tekan Enter untuk langsung menambahkan produk ke keranjang. Tidak memerlukan izin kamera.
- **Opname massal.** Hitung fisik semua stok sekaligus dalam satu layar, lalu simpan semua penyesuaian dalam satu transaksi.

### Peningkatan

- **Ekspor CSV dan PDF sekarang berhasil.** Path FileProvider diperbaiki sehingga file laporan benar-benar bisa dibagikan.
- **PIN dilindungi PBKDF2 dengan salt acak** dan iterasi 120.000. PIN lama otomatis di-upgrade saat berhasil diverifikasi.
- **Hapus PIN wajib memasukkan PIN saat ini**, sehingga kunci tidak bisa dimatikan dari layar yang sudah terbuka.
- **Laporan, Beranda, dan impor tidak lagi macet di loading** saat query gagal; ada pesan error dan tombol Coba lagi.
- **CI menjalankan lint**, dan workflow rilis menjalankan unit test sebelum mempublish APK.

### Perbaikan

- **Poin yang ditukar dikembalikan** saat transaksi dibatalkan. Sebelumnya pelanggan kehilangan poin tersebut permanen.
- **Backup format v8** menyimpan jumlah poin yang ditukar per transaksi; backup lama tetap bisa dipulihkan.
- **Migrasi database otomatis v7 ke v8** tanpa menghapus data lama.
- **Locale resource Indonesia diperbaiki** dari `in` menjadi `id` untuk per-app language di Android 13 ke atas.
- **Guard overflow** pada perhitungan total keranjang dengan jumlah sangat besar.
- **Kategori resource tidak lagi bentrok** dengan kode locale lama.

## v2.5.0

Diskon dan loyalti yang lebih lengkap, target penjualan, serta pengamanan backup hasil audit lapisan data.

### Fitur baru

- **Diskon persen di kasir.** Pilih diskon dalam Rupiah atau Persen; potongan dihitung dari subtotal dan tidak pernah melebihi total belanja.
- **Tukar poin loyalti.** Pelanggan bernama bisa menukar poin menjadi potongan harga (1 poin = Rp100). Poin dipotong dan poin baru dari transaksi dicatat dalam satu transaksi database.
- **Target penjualan.** Atur target harian dan bulanan dari Keuangan; Beranda menampilkan progres omzet terhadap target tersebut.

### Peningkatan

- **Backup lebih aman.** File dengan struktur salah, versi tidak dikenal, atau tanpa tabel inti kini ditolak sebelum database dihapus. Ekspor backup dijalankan dalam satu transaksi agar isinya konsisten.
- **Pembayaran tunai divalidasi.** Kasir menolak transaksi Tunai ketika uang diterima kurang dari total.
- **Pencarian transaksi terakhir lebih cepat** memakai query SQL berstatus SELESAI dengan batas satu baris.
- **Seluruh riwayat kasbon dan gaji tampil**, tidak dibatasi 100 baris.
- **Neraca menunjukkan kas negatif** apa adanya, sehingga overdraft tidak tersembunyi.

### Perbaikan

- **Diskon melebihi subtotal ditolak** di repository, bukan hanya disembunyikan di tampilan.
- **Backup format v7** mencakup target penjualan; backup versi lama tetap dapat dipulihkan.
- **Migrasi database otomatis v6 ke v7** tanpa menghapus data lama.
- **Aturan promosi dan penukaran poin** berada di use case murni dengan tes unit.

## v2.4.0

Laporan keuangan mendalam dan perbaikan lanjutan hasil audit UI, navigasi, dan konsistensi kas.

### Fitur baru

- **Laporan Keuangan Lengkap.** Tab Neraca menampilkan aset lancar (kas, piutang, persediaan, kasbon), liabilitas hutang usaha, dan ekuitas bersih.
- **Rincian Saldo Kas.** Rincian semua komponen kas masuk dan kas keluar, termasuk pembayaran hutang usaha dan kasbon yang sebelumnya tidak tercatat.
- **Kategori Biaya.** Pengeluaran operasional dikelompokkan per kategori dengan persentase untuk hari ini, 7 hari, 30 hari, atau bulan ini.

### Peningkatan

- **Saldo kas kini mencerminkan semua arus uang.** Pembayaran hutang usaha dan kasbon karyawan mengurangi kas; gaji dan pengeluarannya kini ditulis dalam satu transaksi database yang sama.
- **Tampilan Keuangan segar saat kembali** dari layar lain, sehingga saldo tidak basi.
- **Label dan pesan mengikuti bahasa aplikasi**, termasuk status batal, stok, kuantitas terjual, dan pesan snackbar.

### Perbaikan

- **Crash saat membuka detail pemasok "Tanpa pemasok"** sudah diatasi dengan penanda rute khusus.
- **Tombol Bayar gaji tidak lagi terkunci** setelah pembayaran sebagian; sisa gaji tetap bisa dibayar.
- **Pesan snackbar piutang** kini membedakan utang baru tercatat dari pembayaran tercatat.
- **Pesan error backup** menampilkan teks yang bisa dipahami, bukan kode teknis.
- **Laporan keuangan tidak tertukar periode** saat filter diganti cepat.
- **Rumus laba ditahan dan neraca** dipindahkan ke use case murni dan diberi tes unit.

## v2.3.0

Audit mendalam dan perbaikan anomali, ditambah modul Hutang Usaha yang tetap berjalan offline penuh.

### Fitur baru

- **Buku Hutang Usaha.** Catat tagihan pemasok dengan nominal, jatuh tempo, dan catatan. Total hutang belum lunas tampil di ringkasan Keuangan.
- **Bayar hutang.** Cicilan berapa pun; pembayaran melebihi sisa tagihan ditolak dan lunas otomatis saat terbayar penuh.
- **Filter dan pencarian.** Pisahkan hutang belum lunas dan lunas, cari pemasok, dan tandai tagihan yang jatuh temponya terlewat.
- **Konfirmasi ke pemasok.** Kirim pengingat pembayaran lewat WhatsApp atau aplikasi lain yang tersedia.

### Peningkatan

- **Backup format v6** mencakup hutang usaha dan data absensi yang sebelumnya tidak ikut tercadangkan. Backup lama tetap bisa dipulihkan.
- **Migrasi database otomatis v5 ke v6** tanpa menghapus data lama.

### Perbaikan

- **Impor CSV kini mempertahankan pecahan stok.** Sebelumnya stok 2,5 kg tercatat sebagai 2 kg tanpa pemberitahuan.
- **Nomor baris error CSV** kini sesuai nomor baris di editor teks walau ada baris kosong.
- **Batal penjualan hutang** tidak lagi mengurangi saldo kas dari uang yang sudah diterima pelanggan.
- **Harga beli 0 ditolak** saat stok masuk, sehingga HPP rata-rata tidak rusak.
- **Laporan tidak tertukar** lagi saat pengguna mengganti periode dengan cepat; ekspor memakai rentang yang sedang ditampilkan.
- **Ekspor PDF dan CSV tidak crash** lagi saat gagal menulis file atau tidak ada aplikasi penerima.
- **Pembayaran gaji yang gagal** kini dilaporkan, bukan dianggap berhasil. Status Lunas pada gaji juga tampil dengan benar.
- **Validasi lebih ketat** pada angka terlalu besar, jumlah negatif, diskon negatif, dan nama pelanggan kosong.
- **Pembulatan rupiah konsisten** antara keranjang kasir, penjualan, stok masuk, dan nilai persediaan.
- **Nama usaha tetap tersimpan** walau entri profil hilang setelah pemulihan backup.
- **Teks Tersimpan mengikuti bahasa** aplikasi, tidak lagi selalu Bahasa Indonesia.

## v2.2.0

Modul Karyawan dan Gaji, lanjutan roadmap Fase 3 yang tetap jalan offline penuh.

### Fitur baru

- **Data karyawan.** Tambah, ubah, nonaktifkan karyawan dengan nama, jabatan, telepon, dan upah harian.
- **Absensi harian.** Tandai Hadir, Izin, Sakit, atau Alfa per karyawan per tanggal; upah dihitung dari status Hadir dan disimpan sebagai snapshot agar perubahan upah tidak mengubah riwayat.
- **Kasbon.** Catat uang muka yang diambil karyawan; otomatis dipotong saat penggajian.
- **Penggajian.** Hitung upah per karyawan untuk bulan berjalan atau bulan sebelumnya, lalu bayar sekali ketuk. Pembayaran gaji otomatis tercatat sebagai pengeluaran kategori Gaji.
- **Riwayat gaji** tersimpan lengkap dengan nama karyawan dan periode.

### Peningkatan

- **Format backup v5** mencakup karyawan, absensi, kasbon, dan riwayat gaji; backup lama tetap bisa dipulihkan.
- **Migrasi database otomatis v4 ke v5** tanpa menghapus data lama.

## v2.1.0

Optimalisasi performa tanpa fitur baru.

### Peningkatan

- **Beranda lebih cepat.** Semua pembacaan data independen (omzet, laba, stok menipis, piutang, kesehatan usaha) kini berjalan paralel, bukan berurutan.
- **Grafik tren jauh lebih ringan.** Dulu 14 query SQL per refresh, sekarang 2 query agregat; hari tanpa transaksi tetap ditampilkan dengan nilai nol.
- **Ekspor laporan tidak lagi mem-blok UI.** Penulisan file PDF/CSV dipindah ke thread IO.
- **Formatter tanggal dan rupiah thread-safe**, menghindari hasil acak saat dipanggil bersamaan.

## v2.0.0

Fitur manajemen yang dimantapkan dan tampilan yang lebih rapi.

### Fitur baru

- **Atur pin produk dari Stok.** Tambah atau ubah produk kini punya opsi "Sematkan di kasir"; produk pin muncul paling atas di Kasir tanpa perlu membuka Kasir.
- **Status pin tidak hilang saat produk diedit.**

### Peningkatan

- **Format backup v4** menyimpan status pin produk; backup versi lama tetap bisa dipulihkan.
- **.kotlin** (metadata compiler) tidak lagi ikut tersimpan di git.

## v1.9.0

Audit lanjutan pada fitur inti, fokus pada konsistensi data dan tampilan.

### Peningkatan

- **Pembatalan transaksi lebih aman.** Membatalkan dua kali tidak lagi mengembalikan stok dua kali; transaksi yang sudah dibatalkan ditolak.
- **Poin loyalti ikut dikoreksi saat transaksi dibatalkan.** Poin, jumlah kunjungan, dan total belanja pelanggan dikurangi sesuai transaksi yang dibatalkan.
- **Grafik tren di Beranda** kini menampilkan label tanggal di bawah setiap batang, supaya mudah dibaca.
- **Laba bersih di Laporan** berwarna hijau saat untung dan merah saat rugi.
- **Riwayat penjualan** ikut diperbarui saat kamu kembali dari Kasir.

## v1.8.0

Audit lanjutan, perbaikan alur data, dan detail pembelian per pemasok.

### Fitur baru

- **Detail belanja per pemasok.** Ketuk pemasok di layar Pemasok untuk melihat seluruh transaksi pembelian dari pemasok itu dalam 30 hari, 90 hari atau 12 bulan terakhir, lengkap dengan total per periode.
- **Tombol Uang pas** di kolom uang diterima saat pembayaran Tunai: satu ketuk mengisi nominal sesuai total.

### Peningkatan

- **Laporan selalu segar** saat kamu kembali dari Kasir, sehingga angka omzet dan laba langsung diperbarui.
- **Ulangi transaksi terakhir kini memeriksa stok**: produk yang stoknya sudah tidak cukup dilewati, bukan masuk keranjang lalu gagal saat disimpan.

## v1.7.0

Fitur ulangi transaksi untuk mempercepat kasir.

### Fitur baru

- **Ulangi transaksi terakhir.** Satu ketuk di Kasir mengisi keranjang dengan isi dari transaksi terakhir yang selesai; produk diarsipkan atau stok kosong otomatis dilewati.

## v1.6.0

Desain lebih rapi dan produk terlaris cepat muncul di kasir.

### Fitur baru

- **Produk terlaris disematkan ke atas kasir.** Ketuk pin pada kartu produk; produk pin muncul paling atas, produk lain menyusul. Cocok untuk barang yang paling sering dibeli.
- **Sapaan sesuai waktu di Beranda.** Selamat pagi, siang, sore atau malam muncul sesuai jam perangkat.

### Peningkatan

- **Status pin produk** tersimpan permanen; tidak berubah saat pindah perangkat (ikut backup).
- **Header Beranda** membaca nama usaha kamu dengan sapaan waktu.

## v1.5.0

Poles desain, modul Pemasok, dan riwayat keuangan lebih lengkap.

### Fitur baru

- **Modul Pemasok.** Layar baru di Keuangan menampilkan daftar pemasok dari riwayat pembelian (kode pembelian diinput bebas, misal "Distributor Jawa"), total belanja per pemasok, jumlah transaksi, dan tanggal transaksi terakhir.
- **Baris pembelian stok di riwayat keuangan.** Setiap kali stok masuk, tercatat di Riwayat keuangan sebagai pengeluaran dengan label pemasoknya.
- **Kartu statistik lebih lapang, ikon dalam chip kecil, dan empty state lebih ramah.**

### Peningkatan

- **Komponen desain disederhanakan dan dipadukan** (rounded corner 20dp, tonal icons).

## v1.4.0

Riwayat penjualan lengkap dan impor produk dari CSV, plus penghapusan kode deprecated.

### Fitur baru

- **Riwayat penjualan.** Layar baru berisi seluruh transaksi per periode (7, 30, 90 hari), dengan omzet per periode, tombol bagikan struk, dan batal transaksi dengan pengembalian stok. Akses dari Kasir > Lihat semua transaksi.
- **Impor produk dari CSV.** Siapkan file teks dengan kolom nama, satuan, harga beli, harga jual, stok, stok minimum, barcode (opsional) dan kategori (opsional). Impor massal seratus baris dalam hitungan detik. Dapatkan contoh format langsung dari aplikasi.
- **Parser CSV canggih.** Mendukung pemisah koma atau titik koma, sel dengan tanda kutip yang berisi pembatas, baris judul kolom opsional, penanganan BOM, dan format angka Indonesia (titik seribu, koma desimal).

### Peningkatan

- **Locale deprecated diganti** dengan Locale.forLanguageTag("id-ID") di seluruh kode; tidak ada lagi warning deprecation.
- **Ikon WhatsApp modern** di layar Piutang dan Peringatan stok.

## v1.3.0

Fitur lanjutan kasir dan laporan, plus perbaikan performa dan polesan UI/UX.

### Fitur baru

- **Kalkulator kembalian (Tunai).** Saat memilih metode bayar Tunai, isi uang yang diterima dan Kalkulasa langsung menghitung kembaliannya.
- **Manajemen kategori produk.** Tambah, ubah nama, dan hapus kategori langsung dari tab Produk di Stok.
- **Produk paling menguntungkan.** Laporan menampilkan lima produk dengan laba terbesar untuk periode yang dipilih, lengkap dengan jumlah terjual dan untung.

### Peningkatan

- **Splash screen branded** dengan logo Kalkulasa.
- **Kompatibilitas dan kebersihan kode**: pengganti Locale deprecated, ikon WhatsApp modern.
- **Perbaikan peringatan di layar Piutang** (ikon auto-mirror).

## v1.2.0

Yang baru: Mode Warung untuk pemilik usaha pemula, program poin loyalti pelanggan, dan saran restok otomatis.

### Fitur baru

- **Mode Warung.** Tampilan super sederhana untuk pemilik usaha yang baru belajar, tombol besar dan hanya angka yang paling penting. Ganti ke Mode Pro kapan pun di Pengaturan > Tampilan.
- **Pelanggan dan poin loyalti.** Isi nama pelanggan saat penjualan (opsional), setiap rupiah 1.000 otomatis jadi 1 poin. Layar Pelanggan menunjukkan riwayat poin, kunjungan dan total belanja per pelanggan, dengan opsi reset poin.
- **Saran Restok.** Kalkulasa menandai produk yang stoknya di bawah batas minimum dan menghitung berapa buah yang harus dipesan ulang (target dua kali lipat stok minimum), bisa langsung dibagikan sebagai pesan WhatsApp ke pemasok.
- **Catatan nama pelanggan di semua penjualan.** Nama pelanggan tidak hanya untuk jualan Hutang; siapa pun yang diisi namanya otomatis terkumpul poinnya.

### Peningkatan

- **Ekspor CSV** tidak lagi menyertakan transaksi yang dibatalkan.
- **Migrasi database otomatis v2 ke v3**; data lama aman.
- **Backup format v3** mencakup data pelanggan dan poin; restore untuk backup v1 dan v2 tetap didukung.

## v1.1.0

Modul pelanggan dan piutang, struk digital yang bisa dibagikan, dan skor kesehatan usaha langsung di Beranda.

### Fitur baru

- **Modul Piutang.** Catat utang pelanggan dari penjualan (pilih Hutang di kasir) atau entri manual; bayar sebagian atau lunas dengan validasi pembayaran berlebih ditolak; buku utang dengan tab Belum lunas / Lunas; ingatkan pelanggan lewat WhatsApp dengan satu ketukan.
- **Penjualan Hutang di kasir.** Pilih metode bayar Hutang, isi nama pelanggan, penjualan tercatat dan utang otomatis muncul di buku Piutang. Membatalkan transaksi Hutang otomatis menghapus utangnya.
- **Struk digital.** Setelah penjualan tersimpan, bagikan struk lewat WhatsApp atau aplikasi lain dalam satu ketukan; struk juga bisa dibagikan per transaksi di daftar transaksi hari ini.
- **Skor Kesehatan Usaha.** Beranda menampilkan skor 0-100 dengan verdict Prima / Sehat / Cukup / Perlu perhatian, dirinci dari margin, laba, nilai persediaan, piutang dan saldo kas, beserta tiga saran paling berdampak.
- **Bahasa aplikasi bisa diganti.** Pengaturan > Bahasa: Bahasa Indonesia (default) atau English, langsung berlaku tanpa restart.

### Peningkatan

- **Bahasa Indonesia jadi default proyek** di aplikasi, README, metadata repo dan release notes; English tetap ada sebagai bahasa kedua.
- **Saldo kas lebih akurat**: penjualan Hutang tidak dihitung sebagai kas masuk; pembayaran piutang masuk saat diterima.
- **Riwayat stok lebih cepat** dimuat (query join tunggal, tanpa N+1).
- **Backup lebih aman**: versi backup didukung hingga skema terbaru, file divalidasi penuh sebelum data diganti, maksimum 100 MB.

### Perbaikan bug

- **Restore backup tidak lagi rawan crash**; proses parsing dan restore berjalan di IO thread dengan transaksi database atomik.
- **Crash SQLCipher saat pertama jalan** diperbaiki dengan memuat native library di Application.
- **Izin jaringan tidak lagi terdaftar** setelah WorkManager yang tidak terpakai dihapus; manifest sekarang nol izin runtime.

## v1.0.0

Rilis pertama Kalkulasa: pencatatan stok dan kas offline untuk UMKM, dengan kasir satu ketuk dan modal per barang otomatis.

### Fitur baru

- **Kasir satu ketuk.** Ketuk produk ke keranjang, beri diskon rupiah, pilih tunai / transfer / QRIS sebagai label pembayaran; penjualan mengurangi stok dengan modal per barang tercatat per item.
- **Manajemen produk dan stok.** Tambah, ubah, cari, arsipkan dan kembalikan produk; stok masuk dengan harga beli; penyesuaian stok dengan alasan; riwayat pergerakan lengkap.
- **Modal per barang (HPP) otomatis.** Stok masuk menghitung ulang rata-rata tertimbang; laba historis tidak berubah saat harga berubah.
- **Peringatan stok menipis.** Beranda dan Stok menandai produk yang stoknya di batas minimum atau kurang.
- **Modul keuangan.** Modal awal dan tambahan modal, prive tercatat terpisah, pengeluaran operasional per kategori, dan saldo kas yang hidup.
- **Beranda.** Omzet, untung bersih, jumlah transaksi, jumlah stok menipis, tren omzet 7 hari dan produk terlaris.
- **Laporan.** Laba rugi sederhana untuk hari ini, 7 hari, 30 hari atau bulan ini; nilai persediaan; ekspor PDF dan CSV; bagikan ringkasan via WhatsApp.
- **Database lokal terenkripsi.** Database SQLCipher dengan kunci yang digembok Android Keystore; tanpa jaringan, tanpa izin, tanpa akun.
- **Backup dan pulihkan.** Backup JSON lengkap ke folder Unduhan dan pulihkan di ponsel yang sama atau baru.
- **Kunci PIN dan tema.** PIN 6 digit opsional, plus tema terang, gelap dan ikut sistem.
- **Bahasa Indonesia dan English.** Bahasa Indonesia adalah default; English mengikuti bahasa perangkat.
