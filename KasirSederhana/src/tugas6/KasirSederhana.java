/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugas6;

import java.util.Scanner;

public class KasirSederhana {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double totalBelanja, uangBayar, diskon = 0, totalBayar, kembalian;
        String member;
        
        System.out.print("Apakah memiliki kartu member? (ya/tidak) : ");
        member = input.nextLine();
        
        System.out.print("Masukkan total belanja : ");
        totalBelanja = input.nextDouble();
        
        if (member.equalsIgnoreCase("ya")) {
            // Memiliki kartu member
            if (totalBelanja > 500000) {
                diskon = 50000;
            } else if (totalBelanja > 100000) {
                diskon = 15000;
            } else {
                diskon = 0;
            }
        } else {
            // Tidak memiliki kartu member
            if (totalBelanja > 100000) {
                diskon = 10000;
            } else {
                diskon = 0;
            }
        }
        
        totalBayar = totalBelanja - diskon;
        
        System.out.print("Masukkan jumlah uang yang dibayarkan (Rp): ");
        uangBayar = input.nextDouble();
        
        kembalian = uangBayar - totalBayar;
        
        System.out.println("\n===== STRUK PEMBAYARAN =====");
        System.out.println("Total Belanja : Rp" + totalBelanja);
        System.out.println("Diskon        : Rp" + diskon);
        System.out.println("Total Bayar   : Rp" + totalBayar);
        System.out.println("Uang Bayar    : Rp" + uangBayar);
        System.out.println("-----------------------------");
        System.out.println("Kembalian     : Rp" + kembalian);
    }   
    
}
