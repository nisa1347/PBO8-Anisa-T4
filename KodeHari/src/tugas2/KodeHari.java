/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugas2;

import java.util.Scanner;

public class KodeHari {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan kode hari (1-7) : ");
        int kode = input.nextInt();
        
        String hari;
        
        switch(kode){
            case 1 :
                hari = "Senin";
                break;
            case 2 :
                hari = "Selasa";
                break;
            case 3 :
                hari = "Rabu";
                break;
            case 4 :
                hari = "Kamis";
                break;
            case 5 :
                hari = "Jumat";
                break;
            case 6 :
                hari = "Sabtu";
                break;
            case 7 :
                hari = "Minggu";
                break;
            default :
                hari = "Kode hari tidak valid! (1-7)";
        }
        
        System.out.println("Hari ke- " + kode + "adalah : " + hari);
        
    }
    
}
