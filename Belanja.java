package belanja;
import java.io.*;
public class Belanja {
    public static void main(String[] args) throws IOException {
        DataInputStream in = new DataInputStream(System.in);
        
        System.out.print("Nama               : ");
        String nama = in.readLine();
        System.out.print("Total Belanja      : ");
        double totalBelanja = Double.parseDouble(in.readLine());
        System.out.print("Diskon (%)         : ");
        double diskon = Double.parseDouble(in.readLine());
        System.out.print("Jumlah Bayar       : ");
        double bayar = Double.parseDouble(in.readLine());
        
        double potongan = totalBelanja * (diskon / 100);
        double total = totalBelanja - potongan;
        double kembalian = bayar - total;
        
        System.out.println("\n=== STRUK PEMBELIAN ===");
        System.out.println("Nama Pembeli  : " + nama);
        System.out.println("Total Belanja : " + totalBelanja);
        System.out.println("Diskon (%)    : " + diskon);
        System.out.println("Total Setelah Diskon : " + total);
        System.out.println("Bayar         : " + bayar);
        System.out.println("Kembalian     : " + kembalian);
    } 
}

