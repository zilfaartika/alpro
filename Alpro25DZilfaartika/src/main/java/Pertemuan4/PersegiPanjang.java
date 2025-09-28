package Pertemuan4;

import java.util.Scanner;
import javax.lang.model.SourceVersion;

public class PersegiPanjang { 
    
    public static void main(String[] args) { 
        Scanner baca = new Scanner (System.in); 
        
        double panjang;
        double lebar;
        
        System.out.println("Masukkan Panjang");
        panjang = baca.nextDouble();
        
        System.out.println("Masukkan Lebar");
        lebar = baca.nextDouble();
        
        double luas = panjang*lebar;
        System.out.println("luas: "+luas);
    }
    public SourceVersion getSupportedSourceVersion() {
        return SourceVersion.latest();
    }
}

