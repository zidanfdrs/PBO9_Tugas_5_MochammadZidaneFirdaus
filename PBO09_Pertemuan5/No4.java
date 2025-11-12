
package PBO9_pertemuan5;

import java.util.Scanner;

public class No4 {
    public static void main(String[] args) {
          Scanner input = new Scanner(System.in);
        System.out.print("Masukkan banyak angka : ");
        int n = input.nextInt(); 
        int penjumlahn = 0; 
        int angka = 1; 
        
        System.out.print("Angka ganjil yang ditampilkan: ");

        for (int i = 0; i < n; i++) {
            System.out.print(angka + " ");
            penjumlahn += angka;
            angka += 2;
        }
        System.out.println(); 
        System.out.println("Total penjumlahan : " + penjumlahn);
    }
}
