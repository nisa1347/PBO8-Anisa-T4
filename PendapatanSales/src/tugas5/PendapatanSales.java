/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugas5;

import java.util.Scanner;

public class PendapatanSales {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan total penjualan hari ini (Rp): ");
        double pnjln = input.nextDouble();
        
        double jasa = 0;
        double komisi = 0;
        double totalPendapatan = 0;
        
        if (pnjln <= 2000000){
            jasa = 100000;
            komisi = 0.10 * pnjln;
        }else if (pnjln > 2000000 && pnjln <= 5000000){
            jasa = 200000;
            komisi = 0.15 * pnjln;
        }else if (pnjln > 5000000){
            jasa = 300000;
            komisi = 0.20 * pnjln;
        }
        
        totalPendapatan = jasa + komisi;
        
        System.out.println("\n==== Laporan Pendapatan Salesman ====");
        System.out.println("Total Penjualan : Rp" + pnjln);
        System.out.println("Jasa            : Rp" + jasa);
        System.out.println("Komisi          : Rp" + komisi);
        System.out.println("-----------------------------------");
        System.out.println("Total Pendapatan: Rp" + totalPendapatan);
    }
    
}
