public class Tugas6 {

    public static void main(String[] args) {
        waktuSekarang();
    }

    public static void waktuSekarang() {
        // 1. Hitung total detik, menit, jam, dan hari dari milidetik
        long totalMilidetik = System.currentTimeMillis();
        long totalDetik = totalMilidetik / 1000;
        long detikSekarang = totalDetik % 60;

        long totalMenit = totalDetik / 60;
        long menitSekarang = totalMenit % 60;

        long totalJam = totalMenit / 60;

        // Menambahkan offset +7 jam untuk Waktu Indonesia Barat (WIB)
        long jamWIB = (totalJam + 7) % 24;

        // Menggunakan total jam WIB untuk menentukan sisa hari yang tepat
        long sisaHari = (totalJam + 7) / 24;

        // 2. Hitung tahun
        int tahun = 1970;
        while (sisaHari >= (isKabisat(tahun) ? 366 : 365)) {
            sisaHari -= isKabisat(tahun) ? 366 : 365;
            tahun++;
        }

        // 3. Hitung bulan dan tanggal
        int[] jumlahHariBulan = {31, isKabisat(tahun) ? 29 : 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        String[] namaBulan = {"Januari", "Februari", "Maret", "April", "Mei", "Juni",
                "Juli", "Agustus", "September", "Oktober", "November", "Desember"};

        int indeksBulan = 0;
        while (sisaHari >= jumlahHariBulan[indeksBulan]) {
            sisaHari -= jumlahHariBulan[indeksBulan];
            indeksBulan++;
        }

        long tanggal = sisaHari + 1;

        // 4. Tampilkan hasil
        System.out.printf("Tanggal dan waktu saat ini adalah %s %d, %d %02d:%02d:%02d WIB\n",
                namaBulan[indeksBulan], tanggal, tahun, jamWIB, menitSekarang, detikSekarang);
    }

    // Fungsi pembantu pengecekan tahun kabisat
    public static boolean isKabisat(int tahun) {
        return (tahun % 4 == 0 && tahun % 100 != 0) || (tahun % 400 == 0);
    }
}