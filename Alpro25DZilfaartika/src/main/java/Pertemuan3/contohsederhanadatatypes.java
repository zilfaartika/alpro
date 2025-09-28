/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pertemuan3;

/**
 *
 * @author ASUS
 */
public class contohsederhanadatatypes {
    
    public static void main(String[] args) {
        // Tipe data numerik (bilangan bulat)
        byte angkaByte = 100; // Menyimpan angka dari -128 hingga 127
        short angkaShort = 5000; // Menyimpan angka dari -32,768 hingga 32,767
        int angkaInt = 100000; // Tipe data yang paling umum untuk bilangan bulat
        long angkaLong = 15000000000L; // Untuk bilangan bulat yang sangat besar, diakhiri dengan 'L'

        // Tipe data numerik (bilangan desimal/pecahan)
        float angkaFloat = 5.75f; // Untuk bilangan desimal, diakhiri dengan 'f'
        double angkaDouble = 19.99d; // Tipe data yang paling umum untuk bilangan desimal, diakhiri dengan 'd'

        // Tipe data karakter
        char karakter = 'A'; // Menyimpan satu karakter, diapit oleh tanda kutip tunggal

        // Tipe data boolean
        boolean benarAtauSalah = true; // Hanya bisa bernilai true atau false

        // Tipe data non-primitif yang paling umum: String
        String teks = "Halo, ini adalah contoh String!"; // Menyimpan kumpulan karakter (teks)

        // Mencetak semua nilai variabel ke konsol
        System.out.println("--- Bilangan Bulat ---");
        System.out.println("byte: " + angkaByte);
        System.out.println("short: " + angkaShort);
        System.out.println("int: " + angkaInt);
        System.out.println("long: " + angkaLong);

        System.out.println("\n--- Bilangan Desimal ---");
        System.out.println("float: " + angkaFloat);
        System.out.println("double: " + angkaDouble);

        System.out.println("\n--- Tipe Data Lain ---");
        System.out.println("char: " + karakter);
        System.out.println("boolean: " + benarAtauSalah);
        System.out.println("String: " + teks);
    }
}
