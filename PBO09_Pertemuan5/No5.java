
package PBO9_pertemuan5;

public class No5 {
    public static void main(String[] args) {
        int A = 5; 
        System.out.println("Half Triangle");
        for (int i = 1; i <= A; i++) {
            for (int j = 1; j <= A - i; j++) {
                System.out.print(" ");
            }
        
            for (int k = 1; k <= (2 * i) - 1; k++) {
                System.out.print("*");
            }
            
            
            System.out.println();
        }
         int B = 3;
        System.out.println("Full Triangle");
 
        int max_lebar = 2 * B - 1; 
        
        for (int i = 1; i <= B; i++) {
            int jmlBintang = 2 * i - 1;
            int jmlSpasi = (max_lebar - jmlBintang) / 2;

            for (int j = 1; j <= jmlSpasi; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= jmlBintang; j++) {
                System.out.print("*");
            }
            
            System.out.println(); 
        }
        
        for (int i = B - 1; i >= 1; i--) {
            int jmlBintang = 2 * i - 1;
            int jmlSpasi = (max_lebar - jmlBintang) / 2;

            for (int j = 1; j <= jmlSpasi; j++) {
                System.out.print(" ");
            }

            for (int j = 1; j <= jmlBintang; j++) {
                System.out.print("*");
            }
            
            System.out.println(); 
        }
    }
}
