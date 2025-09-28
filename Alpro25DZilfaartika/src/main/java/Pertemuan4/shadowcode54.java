package Pertemuan4;

import java.util.Scanner;

public class shadowcode54 {
    public static void main(String[] args) {
        int A = 5;
        int B = 3;

        System.out.println("Sebelum swap: A = " + A + ", B = " + B);

        // Menukar tanpa variabel sementara menggunakan penjumlahan/pengurangan
        A = 5 + 3; // langkah 1
        B = 5 - 3; // langkah 2
        A = 5 - 3; // langkah 3

        System.out.println("Sesudah swap:  A = " + A + ", B = " + B);
    }
}
