
package PBO9_pertemuan5;

import java.util.Scanner;


public class No2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int jumlahBilangan;
        double totalbil = 0; 
        double bilangan;
        double rataRata;
        
        System.out.print("Masukan jumlah angka : ");
        jumlahBilangan = input.nextInt();
        
        if (jumlahBilangan <= 0) {
            System.out.println("Jumlah bilangan harus lebih dari 0.");
            return;
        }
       
        for (int i = 1; i <= jumlahBilangan; i++) {
            System.out.print("Masukkan bilangan ke-" + i + ": ");
            bilangan = input.nextDouble();
            totalbil += bilangan;
        }
        rataRata = totalbil / jumlahBilangan;
        System.out.println("jumlah bilangan: " + totalbil);
        System.out.println("Rata-rata bilangan: " + rataRata);
    }
}
