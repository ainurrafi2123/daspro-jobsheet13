import java.util.Scanner;

public class Internet<NoAbsen> {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Deklarasi array berukuran 5 dan variabel penghitung gagal
        double[] hasilUji = new double[5];
        int jumlahGagal = 0;

        // 1. Input kelima hasil uji satu per satu & hitung jumlah uji gagal (bernilai 0)
        for (int i = 0; i < 5; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }

        // 2. Memanggil fungsi hitungRataRata
        double rataRata = hitungRataRata(hasilUji, jumlahGagal);

        // 3. Memanggil fungsi penentu status dan menampilkan hasil
        String status = tentukanStatus(rataRata);

        System.out.println("\n--- Hasil Evaluasi ---");
        System.out.println("Jumlah uji gagal: " + jumlahGagal);
        System.out.printf("Rata-rata kecepatan (uji berhasil): %.2f Mbps\n", rataRata);
        System.out.println("Status koneksi: " + status);

        sc.close();
    }

    // Fungsi Langkah 2: Menghitung rata-rata kecepatan dari uji yang berhasil saja
    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;

        for (double nilai : hasilUji) {
            total += nilai;
        }

        if (jumlahBerhasil == 0) {
            return 0;
        }

        return total / jumlahBerhasil;
    }

    // Fungsi Langkah 3: Menentukan status LAYAK jika rata-rata >= 20, selain itu
    // TIDAK LAYAK
    public static String tentukanStatus(double rataRata) {
        if (rataRata >= 20) {
            return "LAYAK";
        } else {
            return "TIDAK LAYAK";
        }
    }
}
