# Kamus Mini (HashMap)

Aplikasi kamus Inggris → Indonesia berbasis GUI Java Swing.
Tugas mata kuliah Struktur Data, Universitas Muhammadiyah Malang.

## Pembuat
| Nama | NIM |
|------|-----|
| Abby Sahal Chumaidy | 202510370110293 |

## Deskripsi
Kamus Mini adalah program desktop interaktif untuk mencari arti kata dari
Bahasa Inggris ke Bahasa Indonesia. Data kosakata disimpan di `java.util.HashMap`
sehingga pencarian kata berlangsung cepat.

## Fitur
- Mencari terjemahan kata lewat input pada GUI.
- Menyimpan 110 kosakata dalam `HashMap<String, String>` (key = Inggris, value = Indonesia).
- Penanganan exception: jika hasil `get(k)` bernilai `null`, tampil peringatan
  **"Kata tidak ada di kamus"**.
- Input tidak membedakan huruf besar dan kecil (`Apple` dan `apple` sama).
- Spasi di awal dan akhir input dihapus otomatis.
- Pencarian bisa lewat tombol **Terjemahkan** atau tombol **Enter**.
- Peringatan juga muncul jika kolom kata dibiarkan kosong.

## Teknologi
- Java (JDK 17 atau lebih baru)
- Java Swing (`javax.swing`, `java.awt`)
- `java.util.HashMap`

## Struktur Proyek
```
KamusMINI
├── src
│   └── KamusMINI.java
├── screenshots
│   ├── tampilan-awal.png
│   ├── hasil-ditemukan.png
│   └── hasil-tidak-ditemukan.png
├── .gitignore
└── README.md
```

## Cara Menjalankan
1. Pastikan JDK 17 atau lebih baru sudah terpasang (`javac -version`).
2. Clone repository:
   ```bash
   git clone https://github.com/Liushen-cyber/kamus-mini-hashmap.git
   ```
3. Masuk ke folder `src`, lalu compile dan jalankan:
   ```bash
   cd kamus-mini-hashmap/src
   javac KamusMINI.java
   java KamusMINI
   ```

## Cara Penggunaan
1. Ketik kata Bahasa Inggris pada kolom **Kata**, misalnya `apple`.
2. Klik **Terjemahkan** atau tekan **Enter**.
3. Hasil muncul pada kolom **Terjemahan**.
4. Jika kata tidak ada di kamus, muncul peringatan.

## Screenshot

### Tampilan Awal
![Tampilan awal](screenshots/tampilan-awal.png)

### Kata Ditemukan
Contoh: `apple` menghasilkan `apel`.

![Hasil ditemukan](screenshots/hasil-ditemukan.png)

### Kata Tidak Ditemukan
Contoh: `komodo` memunculkan peringatan "Kata tidak ada di kamus".

![Hasil tidak ditemukan](screenshots/hasil-tidak-ditemukan.png)

## Penjelasan Kode
| Bagian | Fungsi |
|--------|--------|
| `kamus` (`HashMap<String, String>`) | Menyimpan pasangan kata Inggris dan artinya. |
| `isiKamus()` | Mengisi HashMap dengan 110 kosakata saat program dimulai. |
| `buatTampilan()` | Membuat komponen GUI: judul, kolom input, tombol, dan status. |
| `terjemahkan()` | Mengambil input, mencari dengan `kamus.get(k)`, lalu menampilkan hasil. |
| `KataTidakDitemukanException` | Exception khusus yang dilempar jika `get(k)` bernilai `null`. |
| `TombolBulat` | Class tombol kustom dengan sudut membulat dan efek hover. |

## Alur Program
1. Program dijalankan, `isiKamus()` memuat semua kosakata ke HashMap.
2. Pengguna mengetik kata, lalu menekan tombol atau Enter.
3. Kata diubah ke huruf kecil dan dicari dengan `kamus.get(k)`.
4. Jika ketemu, terjemahan ditampilkan. Jika `null`, exception dilempar dan peringatan muncul.
