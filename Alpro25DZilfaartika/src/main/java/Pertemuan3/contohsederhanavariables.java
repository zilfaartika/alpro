/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan3;

/**
 *
 * @author ASUS
 */
public class contohsederhanavariables {
    
     public static void main(String[] args) {
        // Menggunakan 'var' untuk deklarasi variabel
        // Tipe data akan otomatis ditentukan oleh Java

        // Java akan tahu ini adalah sebuah String
        var nama = "Agus";

        // Java akan tahu ini adalah sebuah int (bilangan bulat)
        var umur = 30;

        // Java akan tahu ini adalah sebuah double (bilangan desimal)
        var beratBadan = 65.8;

        // Java akan tahu ini adalah sebuah boolean
        var statusAktif = true;

        // Mencetak nilai dan tipe data dari setiap variabel
        System.out.println("--- Menggunakan 'var' ---");
        System.out.println("Nama: " + nama + " (Tipe data: " + nama.getClass().getSimpleName() + ")");
        System.out.println("Umur: " + umur + " (Tipe data terdeteksi sebagai Integer)");
        System.out.println("Berat Badan: " + beratBadan + " (Tipe data terdeteksi sebagai Double)");
        System.out.println("Status: " + statusAktif + " (Tipe data terdeteksi sebagai Boolean)");

        // Anda tetap bisa mengubah nilainya, asalkan tipenya sama
        // umur = "tiga puluh"; // Ini akan menyebabkan ERROR karena tipe data diubah dari int ke String
        umur = 31; // Ini VALID karena tipe datanya tetap int
        System.out.println("Umur setelah ulang tahun: " + umur);
    }
}
