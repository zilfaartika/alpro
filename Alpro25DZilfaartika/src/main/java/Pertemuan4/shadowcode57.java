package Pertemuan4;
import java.util.Scanner;

public class shadowcode57 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Konstanta: persentase komisi = 5%
        final double PERSEN_KOMISI = 0.05;

        // Deklarasi variabel sesuai shadowcode
        System.out.print("Masukkan nama salesman: ");
        String NamaSalesman = sc.nextLine();

        System.out.print("Masukkan nilai penjualan (Rp): ");
        double NilaiPenjualan = sc.nextDouble();

        // Proses: komisi = 0.05 * NilaiPenjualan
        double komisi = PERSEN_KOMISI * NilaiPenjualan;

        // Output (write)
        System.out.println("\n--- Hasil ---");
        System.out.println("Nama Salesman   : " + NamaSalesman);
        System.out.println("Nilai Penjualan : Rp " + NilaiPenjualan);
        System.out.println("Komisi (5%)     : Rp " + komisi);

        sc.close();
    }
}  
