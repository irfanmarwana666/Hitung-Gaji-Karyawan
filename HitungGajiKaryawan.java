import java.util.Scanner;

public class HitungGajiKaryawan {
    public static void main(String[] args) {
        // Membuat scanner untuk input
        Scanner input = new Scanner(System.in);
        
        // Deklarasi variabel
        char golongan;
        int jamLembur;
        double gajiPokok = 0;
        double gajiLembur = 0;
        double totalPenghasilan;
        String namaGolongan = "";
        
        // Menampilkan header program
        System.out.println("====================================");
        System.out.println("   PROGRAM HITUNG GAJI KARYAWAN");
        System.out.println("====================================");
        System.out.println();
        
        // Input golongan
        System.out.print("Masukkan Golongan Karyawan (A/B/C): ");
        golongan = input.next().toUpperCase().charAt(0);
        
        // Input jam lembur
        System.out.print("Masukkan Jam Lembur: ");
        jamLembur = input.nextInt();
        
        // Menentukan gaji pokok berdasarkan golongan menggunakan if
        if (golongan == 'A') {
            gajiPokok = 5000000;
            namaGolongan = "A";
        } else if (golongan == 'B') {
            gajiPokok = 6500000;
            namaGolongan = "B";
        } else if (golongan == 'C') {
            gajiPokok = 9500000;
            namaGolongan = "C";
        } else {
            System.out.println("Golongan tidak valid!");
            System.exit(0);
        }
        
        // Menghitung gaji lembur berdasarkan jam lembur menggunakan if
        if (jamLembur == 1) {
            gajiLembur = 0.30 * gajiPokok;  // 30% dari gaji pokok
        } else if (jamLembur == 2) {
            gajiLembur = 0.32 * gajiPokok;  // 32% dari gaji pokok
        } else if (jamLembur == 3) {
            gajiLembur = 0.34 * gajiPokok;  // 34% dari gaji pokok
        } else if (jamLembur == 4) {
            gajiLembur = 0.36 * gajiPokok;  // 36% dari gaji pokok
        } else if (jamLembur >= 5) {
            gajiLembur = 0.38 * gajiPokok;  // 38% dari gaji pokok
        }
        
        // Menghitung total penghasilan
        totalPenghasilan = gajiPokok + gajiLembur;
        
        // Menampilkan output
        System.out.println();
        System.out.println("====================================");
        System.out.println("         HASIL PERHITUNGAN");
        System.out.println("====================================");
        System.out.println("Golongan            : " + namaGolongan);
        System.out.println("Gaji Pokok          : Rp " + String.format("%,.0f", gajiPokok));
        System.out.println("Jam Lembur          : " + jamLembur + " jam");
        System.out.println("Gaji Lembur         : Rp " + String.format("%,.0f", gajiLembur));
        System.out.println("------------------------------------");
        System.out.println("TOTAL PENGHASILAN   : Rp " + String.format("%,.0f", totalPenghasilan));
        System.out.println("====================================");
        
        // Menutup scanner
        input.close();

    }
}