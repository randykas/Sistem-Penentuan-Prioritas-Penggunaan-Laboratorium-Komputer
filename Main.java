import java.util.Locale;
import java.util.Scanner;

/**
 * PROJECT UTS ALGORITMA PEMROGRAMAN
 * Nama : Randyka Aditya Pratama
 * NIM  : 2609076039
 * Studi kasus bebas : Sistem Penentuan Prioritas Penggunaan Laboratorium Komputer
 *
 * Setiap permintaan penggunaan laboratorium dinilai dari tiga faktor:
 *   1. Jenis kegiatan  (maks. 40 poin)
 *   2. Urgensi 1-5     (maks. 40 poin)
 *   3. Durasi          (maks. 20 poin, durasi pendek lebih mudah dijadwalkan)
 * Skor total (maks. 100) dipakai untuk mengurutkan permintaan dan menyusun
 * jadwal harian secara berurutan dari prioritas tertinggi.
 */
public class Main {

    // ---------- Konstanta ----------
    static final int MAKS_DATA = 20;                    // jumlah permintaan maksimum
    static final double DURASI_MIN = 0.5;               // jam
    static final double DURASI_MAKS = 8.0;              // jam
    static final int BOBOT_URGENSI = 8;                 // poin per tingkat urgensi (1-5)
    static final int BATAS_TINGGI = 80;                 // skor >= 80 : prioritas TINGGI
    static final int BATAS_SEDANG = 60;                 // skor >= 60 : prioritas SEDANG

    static final String[] NAMA_JENIS = {
        "Ujian", "Praktikum", "Penelitian/Skripsi", "Pelatihan/Workshop", "Organisasi/Lainnya"
    };
    static final int[] SKOR_JENIS = {40, 30, 25, 15, 10};

    static final Locale ID = Locale.forLanguageTag("id-ID");
    static final Scanner input = new Scanner(System.in);

    // ---------- Data permintaan (array paralel) ----------
    static String[] namaKegiatan = new String[MAKS_DATA];
    static int[]    jenis        = new int[MAKS_DATA];     // 1..5
    static int[]    urgensi      = new int[MAKS_DATA];     // 1..5
    static double[] durasi       = new double[MAKS_DATA];  // jam
    static int      banyak = 0;

    // =====================================================
    //  PROGRAM UTAMA
    // =====================================================
    public static void main(String[] args) {
        int pilihan;

        do {
            tampilkanMenu();
            pilihan = bacaPilihanMenu();

            switch (pilihan) {
                case 1: menuTambah();      break;
                case 2: menuLihat();       break;
                case 3: menuPeringkat();   break;
                case 4: menuJadwal();      break;
                case 5: menuCari();        break;
                case 6: menuHapus();       break;
                case 7: menuInformasi();   break;
                case 8:
                    System.out.println("\nTerima kasih. Program selesai.");
                    break;
                default:
                    System.out.println("\n[ERROR] Pilihan menu tidak valid. Pilih angka 1 sampai 8.");
            }

            if (pilihan != 8) {
                System.out.print("\nTekan Enter untuk kembali ke menu utama...");
                bacaBaris();
            }
        } while (pilihan != 8);
    }

    // =====================================================
    //  TAMPILAN MENU
    // =====================================================
    static void tampilkanMenu() {
        System.out.println();
        System.out.println("=============================================");
        System.out.println("  PRIORITAS PENGGUNAAN LABORATORIUM KOMPUTER");
        System.out.println("=============================================");
        System.out.println("Permintaan tersimpan: " + banyak + " dari " + MAKS_DATA);
        System.out.println("1. Tambah permintaan penggunaan lab");
        System.out.println("2. Lihat daftar permintaan");
        System.out.println("3. Peringkat prioritas");
        System.out.println("4. Susun jadwal harian");
        System.out.println("5. Cari permintaan berdasarkan nama");
        System.out.println("6. Hapus satu permintaan");
        System.out.println("7. Informasi program");
        System.out.println("8. Keluar");
        System.out.print("Pilih menu: ");
    }

    // =====================================================
    //  PROSES MENU
    // =====================================================

    /** Menu 1: menambah satu permintaan. */
    static void menuTambah() {
        System.out.println("\n--- TAMBAH PERMINTAAN ---");
        if (banyak >= MAKS_DATA) {
            System.out.println("[ERROR] Daftar penuh (maksimum " + MAKS_DATA + " permintaan). Hapus data terlebih dahulu.");
            return;
        }

        String nama = bacaTeks("Nama kegiatan                  : ");

        System.out.println("Jenis kegiatan:");
        for (int k = 0; k < NAMA_JENIS.length; k++) {
            System.out.println("  " + (k + 1) + ". " + NAMA_JENIS[k]);
        }
        int j = bacaBulat("Pilih jenis (1-5)               : ", 1, 5);
        int u = bacaBulat("Urgensi (1=rendah ... 5=sangat mendesak): ", 1, 5);
        double d = bacaDurasi("Durasi (jam, kelipatan 0,5)    : ");

        namaKegiatan[banyak] = nama;
        jenis[banyak] = j;
        urgensi[banyak] = u;
        durasi[banyak] = d;
        banyak++;

        int skor = hitungSkor(banyak - 1);
        System.out.println("\nData tersimpan: " + nama + " | skor " + skor + " | prioritas " + kategori(skor));
    }

    /** Menu 2: menampilkan seluruh permintaan sesuai urutan masuk. */
    static void menuLihat() {
        System.out.println("\n--- DAFTAR PERMINTAAN (URUTAN MASUK) ---");
        if (banyak == 0) {
            System.out.println("Belum ada data. Gunakan menu 1 untuk menambah permintaan.");
            return;
        }

        int jmlTinggi = 0, jmlSedang = 0, jmlRendah = 0;
        double totalJam = 0, totalSkor = 0;

        System.out.println("No | Kegiatan               | Jenis                | Urg | Durasi | Skor | Prioritas");
        System.out.println("---+------------------------+----------------------+-----+--------+------+----------");
        for (int k = 0; k < banyak; k++) {
            int skor = hitungSkor(k);
            String kat = kategori(skor);
            totalJam += durasi[k];
            totalSkor += skor;
            if (kat.equals("TINGGI")) jmlTinggi++;
            else if (kat.equals("SEDANG")) jmlSedang++;
            else jmlRendah++;
            System.out.println(String.format(ID, "%2d | %-22s | %-20s | %3d | %6.1f | %4d | %s",
                    k + 1, potong(namaKegiatan[k], 22), NAMA_JENIS[jenis[k] - 1], urgensi[k], durasi[k], skor, kat));
        }

        System.out.println("\nJumlah permintaan : " + banyak);
        System.out.println("Total durasi      : " + fmt(totalJam) + " jam");
        System.out.println("Rata-rata skor    : " + fmt(totalSkor / banyak)); // banyak > 0
        System.out.println("Kategori          : TINGGI=" + jmlTinggi + ", SEDANG=" + jmlSedang + ", RENDAH=" + jmlRendah);
    }

    /** Menu 3: menampilkan peringkat setelah diurutkan. */
    static void menuPeringkat() {
        System.out.println("\n--- PERINGKAT PRIORITAS ---");
        if (banyak == 0) {
            System.out.println("Belum ada data. Gunakan menu 1 untuk menambah permintaan.");
            return;
        }

        int[] urutan = urutkanPrioritas();

        System.out.println("Rank | Kegiatan               | Jenis | Urg | Durasi | Skor (J+U+D)      | Prioritas");
        System.out.println("-----+------------------------+-------+-----+--------+-------------------+----------");
        for (int r = 0; r < banyak; r++) {
            int k = urutan[r];
            int sj = SKOR_JENIS[jenis[k] - 1];
            int su = urgensi[k] * BOBOT_URGENSI;
            int sd = skorDurasi(durasi[k]);
            int skor = sj + su + sd;
            System.out.println(String.format(ID, "%4d | %-22s | %5d | %3d | %6.1f | %3d (%2d+%2d+%2d)    | %s",
                    r + 1, potong(namaKegiatan[k], 22), jenis[k], urgensi[k], durasi[k],
                    skor, sj, su, sd, kategori(skor)));
        }
        System.out.println("\nKode jenis: 1=Ujian, 2=Praktikum, 3=Penelitian/Skripsi, 4=Pelatihan, 5=Organisasi");
        System.out.println("Jika skor sama: urgensi lebih tinggi dahulu, lalu durasi lebih singkat, lalu yang lebih dulu masuk.");
    }

    /** Menu 4: menyusun jadwal harian secara berurutan dari prioritas tertinggi. */
    static void menuJadwal() {
        System.out.println("\n--- SUSUN JADWAL HARIAN ---");
        if (banyak == 0) {
            System.out.println("Belum ada data. Gunakan menu 1 untuk menambah permintaan.");
            return;
        }

        int buka  = bacaBulat("Jam buka laboratorium (0-23)   : ", 0, 23);
        int tutup = bacaBulat("Jam tutup laboratorium (" + (buka + 1) + "-24) : ", buka + 1, 24);
        double kapasitas = tutup - buka;          // jam, selalu >= 1

        int[] urutan = urutkanPrioritas();
        boolean[] terjadwal = new boolean[banyak];
        double kursor = buka;                     // waktu kosong berikutnya
        double terpakai = 0;
        int jmlJadwal = 0;

        System.out.println("\nJadwal " + formatJam(buka) + " - " + formatJam(tutup) + " (kapasitas " + fmt(kapasitas) + " jam)");
        System.out.println("No | Waktu       | Kegiatan               | Jenis                | Skor | Prioritas");
        System.out.println("---+-------------+------------------------+----------------------+------+----------");

        for (int r = 0; r < banyak; r++) {
            int k = urutan[r];
            // Muat jika sisa waktu cukup; jika tidak, lewati dan coba permintaan berikutnya
            if (kursor + durasi[k] <= tutup) {
                double mulai = kursor;
                double selesai = kursor + durasi[k];
                kursor = selesai;
                terpakai += durasi[k];
                terjadwal[k] = true;
                jmlJadwal++;
                int skor = hitungSkor(k);
                System.out.println(String.format(ID, "%2d | %s-%s | %-22s | %-20s | %4d | %s",
                        jmlJadwal, formatJam(mulai), formatJam(selesai), potong(namaKegiatan[k], 22),
                        NAMA_JENIS[jenis[k] - 1], skor, kategori(skor)));
            }
        }
        if (jmlJadwal == 0) {
            System.out.println("(tidak ada permintaan yang muat dalam jam operasional)");
        }

        System.out.println("\nPermintaan yang belum terjadwal (ditunda):");
        int jmlTunda = 0;
        for (int r = 0; r < banyak; r++) {
            int k = urutan[r];
            if (!terjadwal[k]) {
                jmlTunda++;
                System.out.println("  - " + namaKegiatan[k] + " (" + fmt(durasi[k]) + " jam, skor " + hitungSkor(k) + ")");
            }
        }
        if (jmlTunda == 0) {
            System.out.println("  (tidak ada, semua permintaan terjadwal)");
        }

        System.out.println("\nTerjadwal         : " + jmlJadwal + " dari " + banyak + " permintaan");
        System.out.println("Jam terpakai      : " + fmt(terpakai) + " dari " + fmt(kapasitas) + " jam");
        System.out.println("Utilisasi lab     : " + fmt(terpakai / kapasitas * 100) + " persen"); // kapasitas >= 1
    }

    /** Menu 5: mencari permintaan berdasarkan kata kunci pada nama. */
    static void menuCari() {
        System.out.println("\n--- CARI PERMINTAAN ---");
        if (banyak == 0) {
            System.out.println("Belum ada data. Gunakan menu 1 untuk menambah permintaan.");
            return;
        }
        String kunci = bacaTeks("Kata kunci nama kegiatan : ").toLowerCase();
        int ditemukan = 0;
        for (int k = 0; k < banyak; k++) {
            if (namaKegiatan[k].toLowerCase().contains(kunci)) {
                ditemukan++;
                int skor = hitungSkor(k);
                System.out.println("No " + (k + 1) + ": " + namaKegiatan[k] + " | " + NAMA_JENIS[jenis[k] - 1]
                        + " | urgensi " + urgensi[k] + " | " + fmt(durasi[k]) + " jam | skor " + skor + " (" + kategori(skor) + ")");
            }
        }
        if (ditemukan == 0) {
            System.out.println("Tidak ada permintaan yang cocok dengan \"" + kunci + "\".");
        } else {
            System.out.println("\nDitemukan " + ditemukan + " permintaan.");
        }
    }

    /** Menu 6: menghapus satu permintaan lalu menggeser data sesudahnya. */
    static void menuHapus() {
        System.out.println("\n--- HAPUS PERMINTAAN ---");
        if (banyak == 0) {
            System.out.println("Tidak ada data untuk dihapus.");
            return;
        }
        int nomor = bacaBulat("Nomor permintaan yang dihapus (1-" + banyak + "): ", 1, banyak);
        int idx = nomor - 1;
        System.out.print("Yakin hapus \"" + namaKegiatan[idx] + "\"? (y/n): ");
        String jawab = bacaBaris().trim().toLowerCase();
        if (jawab.equals("y")) {
            for (int k = idx; k < banyak - 1; k++) {   // geser data ke kiri
                namaKegiatan[k] = namaKegiatan[k + 1];
                jenis[k] = jenis[k + 1];
                urgensi[k] = urgensi[k + 1];
                durasi[k] = durasi[k + 1];
            }
            banyak--;
            namaKegiatan[banyak] = null;
            System.out.println("Permintaan telah dihapus.");
        } else {
            System.out.println("Penghapusan dibatalkan.");
        }
    }

    /** Menu 7: informasi program. */
    static void menuInformasi() {
        System.out.println("\n--- INFORMASI PROGRAM ---");
        System.out.println("Program      : Prioritas Penggunaan Laboratorium Komputer");
        System.out.println("Mata kuliah  : Algoritma Pemrograman");
        System.out.println("Bahasa       : Java");
        System.out.println("Skor total (maks. 100) = skor jenis + skor urgensi + skor durasi");
        System.out.println("  Jenis    : Ujian 40, Praktikum 30, Penelitian/Skripsi 25,");
        System.out.println("             Pelatihan/Workshop 15, Organisasi/Lainnya 10");
        System.out.println("  Urgensi  : tingkat 1-5 dikali " + BOBOT_URGENSI + " (maks. 40)");
        System.out.println("  Durasi   : sampai 2 jam = 20, sampai 4 jam = 12, lebih dari 4 jam = 5");
        System.out.println("Prioritas  : TINGGI skor >= " + BATAS_TINGGI + ", SEDANG skor >= " + BATAS_SEDANG + ", RENDAH di bawahnya");
        System.out.println("Bobot adalah kebijakan contoh dan dapat diubah pada konstanta program.");
    }

    // =====================================================
    //  FUNGSI PERHITUNGAN
    // =====================================================

    /** Skor durasi: durasi pendek mendapat skor lebih tinggi. */
    static int skorDurasi(double jam) {
        if (jam <= 2) {
            return 20;
        } else if (jam <= 4) {
            return 12;
        } else {
            return 5;
        }
    }

    /** Skor total permintaan pada indeks k. */
    static int hitungSkor(int k) {
        return SKOR_JENIS[jenis[k] - 1] + urgensi[k] * BOBOT_URGENSI + skorDurasi(durasi[k]);
    }

    /** Kategori prioritas dari skor total. */
    static String kategori(int skor) {
        if (skor >= BATAS_TINGGI) {
            return "TINGGI";
        } else if (skor >= BATAS_SEDANG) {
            return "SEDANG";
        } else {
            return "RENDAH";
        }
    }

    /** true jika permintaan a harus didahulukan dari permintaan b. */
    static boolean lebihPrioritas(int a, int b) {
        int sa = hitungSkor(a), sb = hitungSkor(b);
        if (sa != sb) return sa > sb;                         // skor lebih besar
        if (urgensi[a] != urgensi[b]) return urgensi[a] > urgensi[b];
        if (durasi[a] != durasi[b]) return durasi[a] < durasi[b];
        return a < b;                                         // yang lebih dulu masuk
    }

    /** Mengurutkan indeks permintaan dari prioritas tertinggi (bubble sort). */
    static int[] urutkanPrioritas() {
        int[] idx = new int[banyak];
        for (int k = 0; k < banyak; k++) {
            idx[k] = k;
        }
        for (int i = 0; i < banyak - 1; i++) {
            for (int j = 0; j < banyak - 1 - i; j++) {
                if (lebihPrioritas(idx[j + 1], idx[j])) {
                    int tmp = idx[j];
                    idx[j] = idx[j + 1];
                    idx[j + 1] = tmp;
                }
            }
        }
        return idx;
    }

    // =====================================================
    //  FUNGSI BANTU: FORMAT DAN INPUT
    // =====================================================

    /** Format jam desimal ke HH:MM, misalnya 9,5 menjadi 09:30. */
    static String formatJam(double jam) {
        int j = (int) jam;
        int m = (int) Math.round((jam - j) * 60);
        return String.format("%02d:%02d", j, m);
    }

    static String potong(String s, int maks) {
        return s.length() <= maks ? s : s.substring(0, maks);
    }

    /** Membaca durasi 0,5 - 8 jam yang merupakan kelipatan 0,5. */
    static double bacaDurasi(String pesan) {
        while (true) {
            double d = bacaAngka(pesan, DURASI_MIN, DURASI_MAKS, true);
            if (d * 2 == Math.floor(d * 2)) {
                return d;
            }
            System.out.println("[ERROR] Durasi harus kelipatan 0,5 jam (contoh: 1; 1,5; 2). Coba lagi.");
        }
    }

    static String bacaTeks(String pesan) {
        while (true) {
            System.out.print(pesan);
            String s = bacaBaris().trim();
            if (!s.isEmpty()) {
                return s;
            }
            System.out.println("[ERROR] Teks tidak boleh kosong. Coba lagi.");
        }
    }

    static int bacaBulat(String pesan, int min, int max) {
        while (true) {
            double nilai = bacaAngka(pesan, min, max, true);
            if (nilai == Math.floor(nilai)) {
                return (int) nilai;
            }
            System.out.println("[ERROR] Harus berupa bilangan bulat. Coba lagi.");
        }
    }

    static double bacaAngka(String pesan, double min, double max, boolean minBoleh) {
        while (true) {
            System.out.print(pesan);
            String s = bacaBaris().trim().replace(',', '.');
            double nilai;
            try {
                nilai = Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Input harus berupa angka (contoh: 2 atau 1,5). Coba lagi.");
                continue;
            }
            if (Double.isNaN(nilai) || Double.isInfinite(nilai)) {
                System.out.println("[ERROR] Angka tidak valid. Coba lagi.");
            } else if (nilai < 0) {
                System.out.println("[ERROR] Nilai tidak boleh negatif. Coba lagi.");
            } else if (nilai < min || (!minBoleh && nilai == min)) {
                String syarat = minBoleh ? "minimal " : "harus lebih besar dari ";
                System.out.println("[ERROR] Nilai " + syarat + fmt(min) + ". Coba lagi.");
            } else if (nilai > max) {
                System.out.println("[ERROR] Nilai melebihi batas maksimum (" + fmt(max) + "). Coba lagi.");
            } else {
                return nilai;
            }
        }
    }

    static int bacaPilihanMenu() {
        String s = bacaBaris().trim();
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    static String bacaBaris() {
        if (!input.hasNextLine()) {
            System.out.println("\nInput berakhir. Program selesai.");
            System.exit(0);
        }
        return input.nextLine();
    }

    static String fmt(double x) {
        return String.format(ID, "%,.2f", x);
    }
}
