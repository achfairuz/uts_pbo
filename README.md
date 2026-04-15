# UTS - Program Menghitung Luas Lingkaran dan Volume Tabung

## Deskripsi

Proyek ini adalah aplikasi Java sederhana (NetBeans/Ant) untuk menghitung:

- Luas lingkaran alas tabung
- Volume tabung

Perhitungan dilakukan dengan input jari-jari (`radius`) dan tinggi (`tinggi`) yang saat ini diisi langsung pada kode program.

## Struktur Proyek

- `src/uts/tabung.java`
  - Menyimpan properti `radius`, `tinggi`, `luasL`, dan `volumeTabung`
  - Menyediakan method setter/getter
  - Menghitung luas lingkaran dengan rumus `3.14 * radius * radius`
  - Menghitung volume tabung dengan rumus `luasL * tinggi`
- `src/uts/main.java`
  - Titik masuk program
  - Mengisi nilai `radius = 10` dan `tinggi = 20`
  - Menampilkan hasil luas lingkaran dan volume tabung
- `src/uts/luasLingkaran.java`
  - Class turunan dari `tabung`
  - Memiliki properti `luasLingkaran` sendiri, namun saat ini belum dipakai dalam alur utama program
- `build.xml`
  - Skrip Ant utama proyek NetBeans
- `nbproject/*`
  - File konfigurasi proyek NetBeans
- `build/classes/*`
  - Hasil kompilasi (`.class`) dan file marker NetBeans

## Cara Menjalankan

### Opsi 1: NetBeans

1. Buka folder proyek ini di NetBeans.
2. Jalankan project melalui tombol Run.

### Opsi 2: Terminal (jika class sudah terkompilasi)

Perintah dari root proyek:

```bash
java -cp build/classes uts.main
```

## Output Saat Ini

Berdasarkan eksekusi program saat ini:

```text
Luas Lingkaran = 314.0
Volume nya : 6280.0
```

## Catatan Penting

- Pada `nbproject/project.properties`, nilai `main.class` saat ini adalah `uts.UTS`.
- Di source code, class dengan method `main` yang tersedia adalah `uts.main`.
- Jika menjalankan lewat konfigurasi Ant/IDE dan terjadi masalah main class, sesuaikan `main.class` menjadi `uts.main`.

## Versi Java

Dari konfigurasi proyek:

- `javac.source=1.8`
- `javac.target=1.8`

Artinya proyek ditargetkan untuk Java 8.
