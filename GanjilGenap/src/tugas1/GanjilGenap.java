/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tugas1;

import java.util.Scanner;

public class GanjilGenap {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan sebuah bilangan : ");
        int bilangan = input.nextInt();
        
        if (bilangan % 2 == 0){
            System.out.println("adalah bilangan genap" + bilangan);
        }else{
            System.out.println("adalah bilangan ganjil" + bilangan);
        }
    }
    
}
