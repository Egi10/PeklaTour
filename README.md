# Pekla Tour

Aplikasi Android pemesanan paket tour wisata yang dibangun menggunakan **Kotlin** dan **Jetpack Compose**.

![Version](https://img.shields.io/badge/Version-2.1.0-blue)
![Kotlin](https://img.shields.io/badge/Kotlin-2.5.0-7F52FF?logo=kotlin&logoColor=white)
![AGP](https://img.shields.io/badge/AGP-9.5.3-3DDC84?logo=android&logoColor=white)
![Min SDK](https://img.shields.io/badge/Min%20SDK-24-brightgreen)
![Target SDK](https://img.shields.io/badge/Target%20SDK-36-brightgreen)

## Screenshot

<table>
  <tr>
    <td><img src="screenshot/1.png" width="256" alt="Screenshot 1" /></td>
    <td><img src="screenshot/2.png" width="256" alt="Screenshot 2" /></td>
    <td><img src="screenshot/3.png" width="256" alt="Screenshot 3" /></td>
    <td><img src="screenshot/4.png" width="256" alt="Screenshot 4" /></td>
    <td><img src="screenshot/5.png" width="256" alt="Screenshot 5" /></td>
  </tr>
</table>

## Fitur Utama

- **Beranda (Home)**: Menampilkan banner promo, pilihan kategori jenis tour, dan daftar destinasi wisata favorit.
- **Daftar & Detail Wisata**: Menjelajahi daftar paket tour berdasarkan kategori lengkap dengan informasi harga, jumlah peserta (min/maks), durasi, rute perjalanan, fasilitas yang termasuk/tidak termasuk, serta pemesanan tour.
- **Riwayat Pesanan & E-Ticket QR**: Melihat daftar pesanan wisata beserta statusnya dan detail e-ticket yang dilengkapi QR Code.
- **Autentikasi & Profil Pengguna**: Fitur login, registrasi akun, tampilan informasi profil, serta logout dengan penyimpanan sesi lokal.
- **Informasi Developer**: Halaman profil pengembang aplikasi.

## Teknologi & Library

- **Bahasa & UI**: [Kotlin 2.5.0](https://kotlinlang.org/), [Jetpack Compose](https://developer.android.com/compose) (BOM `2026.12.00`), Material Components & Icons, [Navigation Compose](https://developer.android.com/develop/ui/compose/navigation) (`2.10.2`)
- **Arsitektur & State**: MVVM dengan `ViewModel` (`lifecycle-viewmodel-compose` `2.11.1`), Repository Pattern, Kotlin Coroutines & Flow
- **Dependency Injection**: [Koin](https://insert-koin.io/) (BOM `4.2.2`)
- **Networking**: [Retrofit 3](https://square.github.io/retrofit/) (`3.0.0`), Gson Converter, [OkHttp 5](https://square.github.io/okhttp/) (BOM `5.5.1`) + Logging Interceptor
- **Image Loading**: [Coil 3](https://coil-kt.github.io/coil/) (`3.7.0` dengan `coil-compose` & `coil-network-okhttp`)
- **QR Code Generator**: [QRGen Android](https://github.com/kenglxn/QRGen) (`3.0.1`)
- **Build System**: Gradle `9.6.0`, Android Gradle Plugin `9.5.3` (Built-in Kotlin & Gradle Version Catalog)

## Struktur Proyek

```text
app/src/main/java/id/co/egifcb/peklatour/peklatour/
├── data/
│   ├── repository/     # Implementasi repository & domain model (auth, tour)
│   └── source/
│       ├── local/      # Penyimpanan sesi pengguna (SharedPreferences)
│       └── remote/     # Retrofit service, remote data source, & response DTO
├── di/                 # Modul Koin (Network, DataSource, Repository, Preferences, Dispatcher, ViewModel)
├── navigation/         # Definisi route & item navigasi Compose
├── ui/
│   ├── auth/           # Layar Login & Register
│   ├── component/      # Komponen UI reusable (Button, Card, TextField, AlertDialog, TicketShape, dll.)
│   ├── developer/      # Layar profil developer
│   ├── home/           # Layar beranda
│   ├── listtour/       # Daftar wisata & detail wisata
│   ├── order/          # Daftar pesanan tour
│   ├── profile/        # Profil pengguna
│   ├── splashscreen/   # Splash screen
│   ├── theme/          # Tema, warna, tipografi, dan bentuk UI
│   └── ticket/         # Detail e-ticket dengan QR Code
└── until/              # Utilitas format Rupiah & wrapper hasil (PeklaTourResult)
```

## Persyaratan & Cara Menjalankan

### Persyaratan
- **Android Studio** versi terbaru yang mendukung AGP `9.5.3`
- **JDK 17** atau lebih baru
- **Android SDK Platform 37.2** (`compileSdk = 37.2`)
- Perangkat atau emulator Android dengan minimal **Android 7.0 (API 24)**

### Langkah Menjalankan
1. Clone repositori ini:
   ```bash
   git clone https://github.com/Egi10/PeklaTour.git
   ```
2. Buka folder proyek `PeklaTour` di Android Studio.
3. Tunggu proses **Gradle Sync** selesai.
4. *(Opsional)* Jika menggunakan backend Google Apps Script sendiri, sesuaikan `BASE_URL` dan `DEPLOYMENT_ID` pada `app/src/main/java/id/co/egifcb/peklatour/peklatour/di/NetworkModule.kt`.
5. Jalankan aplikasi ke emulator atau perangkat Android melalui tombol **Run** atau perintah:
   ```bash
   ./gradlew :app:assembleDebug
   ```

## Pengembang

**Julsapargi Nursam** — [GitHub @Egi10](https://github.com/Egi10)
