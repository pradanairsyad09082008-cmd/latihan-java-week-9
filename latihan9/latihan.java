 
import java.util.Scanner;



public class latihan {

    public class Persegipanjang{
       
        static double luas(double panjang, double lebar) {
            return panjang * lebar; 

        }
        static double keliling(double panjang, double lebar) {
                return 2 * (panjang + lebar);
        }
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            System.out.println("masukan panjang: ");
            double panjang = input.nextDouble();

            System.out.println("masukan lebar: ");
            double lebar = input.nextDouble();
             System.out.println("\n=== HASIL PERHITUNGAN ===");
        System.out.println("Luas persegi panjang     : " + luas(panjang, lebar));
        System.out.println("Keliling persegi panjang : " + keliling(panjang, lebar));

        input.close();
        }
        }

    
}