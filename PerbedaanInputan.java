package perbedaaninputan;
import java.io.*;
import java.util.*;
public class PerbedaanInputan {

   
    public static void main(String[] args)throws IOException {
        
      // contoh Scanner
        Scanner scan = new Scanner(System.in);
        System.out.print("Masukkan nama (Scanner): ");
        String nama1 = scan.nextLine();
         System.out.println("Menggunakan Scanner       : " + nama1);

        // contoh Buffer
        BufferedReader buffer = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Masukkan nama BufferedReader : ");
        String nama2 = buffer.readLine();
        System.out.println("Menggunakan BufferedReader: " + nama2);
        
    }
    
}