
package PBO9_pertemuan5;

public class No3_FloydsTriangle {
      public static void main(String[] args) {
      int baris = 5; 
        int angka = 1; 
        
        System.out.println("Banyaknya Baris :" + baris);
        
        for (int i = 1; i <= baris; i++) {
            
            for (int j = 1; j <= i; j++) {
                System.out.print(angka + " ");
                angka++; 
            }
            System.out.println();
        }
    }
}
