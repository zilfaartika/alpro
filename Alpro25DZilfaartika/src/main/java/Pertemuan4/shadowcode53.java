package Pertemuan4;

import java.util.Scanner;

public class shadowcode53 {

    public static void main(String[] args) {
        // Deklarasi variabel
        int A, B, C;

        // Scanner untuk input dari keyboard
        Scanner input = new Scanner(System.in);

        // Membaca nilai untuk A dan B
        System.out.print("Masukkan nilai A: ");
        A = input.nextInt();
        System.out.print("Masukkan nilai B: ");
        B = input.nextInt();

        // Menampilkan nilai sebelum pertukaran
        System.out.println("\nSebelum pertukaran:");
        // Perbaikan: Gunakan variabel A dan B untuk menampilkan nilainya
        System.out.println("Nilai A = " + A);
        System.out.println("Nilai B = " + B);

        // Proses pertukaran menggunakan variabel sementara C
        C = A;  // Simpan nilai A ke C
        A = B;  // Isi A dengan nilai B
        B = C;  // Isi B dengan nilai awal A yang ada di C

        // Menampilkan hasil setelah pertukaran
        System.out.println("\nSetelah pertukaran:");
        // Perbaikan: Gunakan variabel A dan B lagi untuk melihat hasil pertukaran
        System.out.println("Nilai A = " + A);
        System.out.println("Nilai B = " + B);
        
        // Menutup scanner untuk menghindari kebocoran memori
        input.close();
    }
}