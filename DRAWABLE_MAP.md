# Peta Drawable Tema

Semua emoji sudah diganti gambar vektor. Satu drawable per item tema.
Penamaan file: `img_<tema>_<nomor>.xml`, nomor diambil dari nama item
(misal item "Buah 1" -> `img_buah_1.xml`).

| Tema (kode) | Nama item | Jumlah | Contoh file |
| --- | --- | ---: | --- |
| `fruit` | Buah | 20 | `img_buah_1.xml` ... `img_buah_20.xml` |
| `food` | Makanan | 88 | `img_makanan_1.xml` ... `img_makanan_88.xml` |
| `animal` | Hewan | 122 | `img_hewan_1.xml` ... `img_hewan_122.xml` |
| `flower` | Bunga & Alam | 100 | `img_bunga_1.xml` ... `img_bunga_100.xml` |
| `objectIcons` | Benda | 150 | `img_benda_1.xml` ... `img_benda_150.xml` |
| `travel` | Kendaraan & Tempat | 120 | `img_kendaraan_1.xml` ... `img_kendaraan_120.xml` |

Total: **600 drawable** (`img_buah_1` s.d. `img_kendaraan_120`),
plus `img_question.xml` untuk kartu tertutup.

## Sinkronisasi ke pla-game

`ThemeData.kt` di repo ini memakai `ThemeItem(imageRes: Int, name: String)`
dengan daftar tema dan nama item yang sama seperti sebelumnya, hanya kolom
emoji diganti referensi `R.drawable.img_<tema>_<nomor>`.
