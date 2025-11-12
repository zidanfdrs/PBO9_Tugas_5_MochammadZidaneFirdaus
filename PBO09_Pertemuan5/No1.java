package PBO9_pertemuan5;

import java.util.Arrays;
import java.util.Scanner;

public class No1 {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        int[] nilai = new int[10];
       
        for(int a = 0; a < 10; a++){
            System.out.print("Masukkan nilai ke-" + (a+1) + " = ");
            nilai[a] = input.nextInt();
        }
        
        Arrays.sort(nilai);
        
           System.out.println("\nNilai dari terbesar ke terkecil:");
        for(int i = 9; i >= 0; i--){
            System.out.print(nilai[i] + " ");
        }

        input.close();
    }
}
