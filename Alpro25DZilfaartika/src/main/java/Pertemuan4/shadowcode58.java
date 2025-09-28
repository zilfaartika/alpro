package Pertemuan4;
import java.util.Scanner;

public class shadowcode58 {
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Konstanta (persentase)
        final double PersenTunjangan = 0.2; // 20% dari gaji pokok
        final double PersenPajak = 0.15;    // 15% dari (gaji pokok + tunjangan)

        // Deklarasi variabel
        String NamaKaryawan;
        double GajiPokok, tunjangan, pajak, GajiBersih;

        // Input (read)
        System.out.print("Masukkan nama karyawan: ");
        NamaKaryawan = sc.nextLine();
        System.out.print("Masukkan gaji pokok: ");
        GajiPokok = sc.nextDouble();

        // Proses perhitungan
        tunjangan = PersenTunjangan * GajiPokok;
        pajak = PersenPajak * (GajiPokok + tunjangan);
        GajiBersih = GajiPokok + tunjangan - pajak;

        // Output (write)
        System.out.println("\n--- Hasil Perhitungan ---");
        System.out.println("Nama Karyawan : " + NamaKaryawan);
        System.out.println("Gaji Pokok    : Rp " + GajiPokok);
        System.out.println("Tunjangan     : Rp " + tunjangan);
        System.out.println("Pajak         : Rp " + pajak);
        System.out.println("Gaji Bersih   : Rp " + GajiBersih);

        sc.close();
    }
}

