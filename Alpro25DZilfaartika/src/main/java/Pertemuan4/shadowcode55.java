package Pertemuan4;
import java.util.Scanner;
public class shadowcode55 {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Deklarasi variabel (sesuai bagian DEKLARASI pada shadowcode)
        int A, B, temp;

        // membaca nilai A dan B (read(A,B))
        System.out.print("Masukkan nilai A: ");
        A = sc.nextInt();
        System.out.print("Masukkan nilai B: ");
        B = sc.nextInt();

        // cetak sebelum pertukaran (write(A,B) sebelum pertukaran)
        System.out.println("Sebelum pertukaran: A = " + A + ", B = " + B);

        // proses pertukaran menggunakan variabel bantu
        temp = A;   // simpan A ke temp
        A = B;      // pindahkan B ke A
        B = temp;   // pindahkan isi temp (A lama) ke B

        // cetak setelah pertukaran (write(A,B) setelah pertukaran)
        System.out.println("Setelah pertukaran: A = " + A + ", B = " + B);

        sc.close();
    }
}
    

