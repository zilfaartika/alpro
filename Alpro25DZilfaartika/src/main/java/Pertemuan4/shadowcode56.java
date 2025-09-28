package Pertemuan4;

import java.util.Scanner;
public class shadowcode56 {
    

    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

        // Deklarasi variabel sesuai shadowcode
        double panjang; // panjang segiempat (cm)
        double lebar;   // lebar segiempat (cm)
        double luas;    // luas segiempat (cm^2)

        // Input (read)
        System.out.print("Masukkan panjang (cm): ");
        panjang = sc.nextDouble();
        System.out.print("Masukkan lebar (cm): ");
        lebar = sc.nextDouble();

        // Proses hitung luas
        luas = panjang * lebar;

        // Output (write)
        System.out.println("Luas persegi panjang = " + luas + " cm²");

        sc.close();
    }
}  

