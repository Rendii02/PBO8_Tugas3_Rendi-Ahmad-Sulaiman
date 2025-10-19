package gayasentripetal;
import java.util.Scanner;
public class GayaSentripetal {

    public static void main(String[] args) {
         Scanner scan = new Scanner(System.in);

        System.out.print("Masukkan massa (kg): ");
        double m = scan.nextDouble();

        System.out.print("Masukkan kecepatan (m/s): ");
        double v = scan.nextDouble();

        System.out.print("Masukkan jari-jari (m): ");
        double r = scan.nextDouble();

        double fc = (m * v * v) / r;

        System.out.println("Gaya Sentripetal (Fc) = " + fc + " N");
    }
    
}
