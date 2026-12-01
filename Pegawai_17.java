import java.util.Scanner;

public class Pegawai_17 {

    // Function 1: Mencari jam terbanyak dalam sehari untuk satu pegawai
    public static int cariJamTerbanyak(int[] jamKerjaPegawai) {
        int max = jamKerjaPegawai[0];
        for (int i = 1; i < jamKerjaPegawai.length; i++) {
            if (jamKerjaPegawai[i] > max) {
                max = jamKerjaPegawai[i];
            }
        }
        return max;
    }

    // Function 2: Menentukan status lembur berdasarkan total jam kerja
    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        } else {
            return "TIDAK LEMBUR";
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input jumlah pegawai
        System.out.print("Masukkan jumlah pegawai: ");
        int jumlahPegawai = input.nextInt();
        input.nextLine(); // Membersihkan buffer newline

        String[] namaPegawai = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        // Input data nama dan jam kerja 5 hari
        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\n--- Data Pegawai ke-" + (i + 1) + " ---");
            System.out.print("Nama pegawai: ");
            namaPegawai[i] = input.nextLine();

            for (int j = 0; j < 5; j++) {
                int jam;
                while (true) {
                    System.out.print("Jam kerja Hari " + (j + 1) + " (0-12): ");
                    jam = input.nextInt();
                    if (jam >= 0 && jam <= 12) {
                        jamKerja[i][j] = jam;
                        break;
                    } else {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                }
            }
            input.nextLine(); // Membersihkan buffer newline
        }

        // Proses dan tampilkan rekap tiap pegawai
        System.out.println("\n=== REKAP JAM KERJA PEGAWAI ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int totalJam = 0;
            for (int j = 0; j < 5; j++) {
                totalJam += jamKerja[i][j];
            }

            // Memanggil kedua function dari main
            int jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(totalJam);

            System.out.println(namaPegawai[i] + " -> Total: " + totalJam + 
                               ", Terbanyak: " + jamTerbanyak + 
                               ", Status: " + status);
        }

        // Hitung total jam kerja seluruh pegawai per hari & cari hari tertinggi
        System.out.println("\n=== REKAP PER HARI ===");
        int maxTotalHari = 0;
        int hariTertinggi = 1;

        for (int j = 0; j < 5; j++) {
            int totalPerHari = 0;
            for (int i = 0; i < jumlahPegawai; i++) {
                totalPerHari += jamKerja[i][j];
            }
            System.out.println("Total Hari " + (j + 1) + ": " + totalPerHari);

            if (j == 0 || totalPerHari > maxTotalHari) {
                maxTotalHari = totalPerHari;
                hariTertinggi = j + 1;
            }
        }

        System.out.println("Hari dengan total jam kerja tertinggi adalah Hari " + hariTertinggi);
        
        input.close();
    }
}
