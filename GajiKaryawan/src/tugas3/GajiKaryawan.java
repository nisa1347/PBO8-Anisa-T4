/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugas3;

import java.util.Scanner;

public class GajiKaryawan {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan NIK : ");
        String nik = input.nextLine();
        
        System.out.print("Masukkan Nama : ");
        String nama = input.nextLine();
        
        System.out.print("Masukkan kode golongan (1-4) : ");
        int kogo = input.nextInt();
        
        System.out.print("Masukkan jumlah anak : ");
        int jmlhank = input.nextInt();
        
        double gajiPokok = 0;
        double tunjanganPasangan = 0;
        double tunjanganAnak = 0;
        double gajiBersih = 0;
        String status = "";
        
         switch (kogo) {
            case 1:
                gajiPokok = 1200000;
                status = "Menikah";
                break;
            case 2:
                gajiPokok = 1500000;
                status = "Belum Menikah";
                break;
            case 3:
                gajiPokok = 1750000;
                status = "Cerai";
                break;
            case 4:
                gajiPokok = 2000000;
                status = "Menikah dan punya anak";
                break;
            default:
                System.out.println("Kode golongan tidak valid!");
                System.exit(0);
        }
         
        if (status.equals("Menikah") || status.equals("Menikah dan punya anak")){
            tunjanganPasangan = 0.10 * gajiPokok;
        }
        
        tunjanganAnak = 0.05 * gajiPokok * jmlhank;
        gajiBersih = gajiPokok + tunjanganPasangan + tunjanganAnak;
        
        System.out.println("\n==== Data Gaji Karyawan ====");
        System.out.println("NIK\t\t: " + nik);
        System.out.println("Nama\t\t: " + nama);
        System.out.println("Golongan\t: " + kogo);
        System.out.println("Status\t\t: " + status);
        System.out.println("Gaji Pokok\t: Rp" + gajiPokok);
        System.out.println("Tunjangan Pasangan : Rp" + tunjanganPasangan);
        System.out.println("Tunjangan Anak\t: Rp" + tunjanganAnak);
        System.out.println("-----------------------------");
        System.out.println("Gaji Bersih\t: Rp" + gajiBersih);
    }
    
}
