# MatchTriple Pro

Game mencocokkan 3 gambar sejenis (Match Triple) untuk Android.

## Cara bermain

1. Semua kartu di papan awalnya tertutup.
2. Ketuk sekali untuk membuka kartu.
3. Ketuk lagi kartu yang sudah terbuka untuk memasukkannya ke kotak penampung.
4. Kumpulkan 3 gambar yang sama agar hilang dan menambah skor.
5. Kalau slot penampung penuh tanpa 3 gambar kembar, game over.

## Gambar

Semua gambar di game ini adalah **vector drawable** (XML) di
`app/src/main/res/drawable/img_*.xml` — tidak ada emoji sama sekali.

- Total **600 gambar**, satu per item tema.
- Daftar tema dan nama item ada di
  `app/src/main/java/com/matchtriple/pro/ThemeData.kt`
  (`ThemeItem(imageRes, name)`).
- Kartu yang masih tertutup memakai `img_question.xml` (tanda tanya).
- Pemetaan lengkap tema -> jumlah item dan contoh file ada di
  `DRAWABLE_MAP.md`.

## Tema

| Tema | Jumlah |
| --- | ---: |
| Buah | 20 |
| Makanan | 88 |
| Hewan | 122 |
| Bunga & Alam | 100 |
| Benda | 150 |
| Kendaraan & Tempat | 120 |
| Campur Semua | 600 |

## Build

GitHub Actions otomatis membangun APK debug setiap push ke `main`
(lihat `.github/workflows/build.yml`).
