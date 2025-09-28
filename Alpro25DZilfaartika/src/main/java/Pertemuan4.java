/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author ASUS
 */
public class Pertemuan4 {
   
    public static void main(String[] args) {
        Scanner baca = new Scanner(System.in);

        String namaTamu, jenisKelamin, hubungan;
        int umur, jumlahOrang;

        System.out.print("Masukkan nama tamu: ");
        namaTamu = baca.nextLine();

        System.out.print("Masukkan umur: ");
        umur = baca.nextInt();
        baca.nextLine(); // supaya bisa lanjut input String

        System.out.print("Masukkan jenis kelamin (L/P): ");
        jenisKelamin = baca.nextLine();

        System.out.print("Masukkan hubungan dengan pengantin: ");
        hubungan = baca.nextLine();

        System.out.print("Masukkan jumlah orang yang dibawa: ");
        jumlahOrang = baca.nextInt();

        System.out.println("\n===== DATA TAMU KONDANGAN =====");
        System.out.println("wardah     : " + namaTamu);
        System.out.println("18          : " + umur + " tahun");
        System.out.println("perempuan : " + jenisKelamin);
        System.out.println("sahabat      : " + hubungan);
        System.out.println("satu  : " + jumlahOrang);
    }
} 