/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugas4;

import java.util.Scanner;

public class TahunKabisat {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan tahun : ");
        int thn = input.nextInt();
        
        boolean isKabisat = false;
        
        if (thn % 400 == 0){
            isKabisat = true;
        }else if (thn % 100 == 0){
            isKabisat = false;
        }else if (thn % 4 == 0){
            isKabisat = true;
        }else{
            isKabisat = false;
        }
        
        if (isKabisat){
            System.out.println("adalah tahun kabisat " + thn);
        }else{
            System.out.println("bukan tahun kabisat " + thn);
        }
        
        input.close();
    }
    
}
