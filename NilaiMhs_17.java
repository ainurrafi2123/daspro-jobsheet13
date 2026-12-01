import java.util.Scanner;

public class NilaiMhs_17 { // Ganti 01 dengan nomor absen Anda

    // Function 1: Menghitung Nilai Akhir (NA)
    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return (0.35 * kuis) + (0.15 * uts) + (0.30 * uas) + (0.20 * rataTugas);
    }

    // Function 2: Menentukan status kelulusan
    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }

    // Method pembantu untuk validasi input nilai (0-100)
    public static double inputNilaiValid(Scanner sc, String label) {
        double nilai;
        while (true) {
            System.out.print("Masukkan nilai " + label + " (0-100): ");
            nilai = sc.nextDouble();
            if (nilai >= 0 && nilai <= 100) {
                return nilai;
            }
            System.out.println("Nilai tidak valid, ulangi!");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String lanjut;

        do {
            System.out.println("\n--- Input Data Mahasiswa ke-" + (jumlahMahasiswa + 1) + " ---");
            System.out.print("Nama mahasiswa: ");
            String nama = sc.nextLine();

            double kuis = inputNilaiValid(sc, "Kuis");
            double uts = inputNilaiValid(sc, "UTS");
            double uas = inputNilaiValid(sc, "UAS");

            double totalTugas = 0;
            for (int i = 1; i <= 5; i++) {
                totalTugas += inputNilaiValid(sc, "Tugas ke-" + i);
            }
            double rataTugas = totalTugas / 5.0;

            // Memanggil kedua function dari main
            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.printf("Hasil -> Nama: %s | Nilai Akhir: %.2f | Status: %s\n", nama, na, status);

            // Rekap statistik
            jumlahMahasiswa++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            sc.nextLine(); // Membersihkan buffer newline
            System.out.print("Tambah mahasiswa? (y/t): ");
            lanjut = sc.nextLine();

        } while (lanjut.equalsIgnoreCase("y"));

        System.out.println("\n=== REKAP NILAI KELAS ===");
        System.out.println("Jumlah mahasiswa  : " + jumlahMahasiswa);
        System.out.println("Jumlah lulus      : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);

        sc.close();
    }
}
