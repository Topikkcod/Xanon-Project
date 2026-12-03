# XANON Android project

Project Android Studio sederhana (Kotlin + WebView) untuk prototipe UI XANON.

## Yang tersedia
- Intro otomatis menggunakan video mata yang diberikan, dikonversi ke MP4 H.264 untuk kompatibilitas Android.
- Empat tab: BUG, PAIRING, RIWAYAT, SETTING.
- Tema hitam dengan aksen ungu.
- Riwayat simulasi disimpan sementara selama aplikasi berjalan.
- Pairing dan tombol aksi adalah DEMO LOKAL saja. Tidak terhubung ke WhatsApp dan tidak mengirim pesan, bug, spam, atau gangguan.

## Membuat APK
1. Ekstrak ZIP ini.
2. Buka Android Studio.
3. Pilih **Open** lalu pilih folder `XANON-Android`.
4. Tunggu Gradle Sync selesai (butuh internet untuk mengunduh Android Gradle Plugin jika belum ada).
5. Pilih **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
6. APK debug biasanya tersedia di `app/build/outputs/apk/debug/app-debug.apk`.

## Persyaratan
- Android Studio versi baru
- JDK 17
- Android SDK Platform 35

Package: `com.xanon.app` · Version: `1.0.0`


Launcher icon: XANON purple X logo is included in the mipmap resources and configured in AndroidManifest.xml.
