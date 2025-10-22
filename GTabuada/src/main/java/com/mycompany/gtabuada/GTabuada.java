/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gtabuada;

/**
 *
 * @author FATEC ZONA LESTE
 */
import java.util.Scanner;

public class GTabuada {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        
try {
        System.out.print("Digite um número para descobrir sua tabuada de 1 a 10: ");
        int numero = scanner.nextInt();
        
     System.out.println("Tabuada do " + numero + ":");
     for(int i = 1; i <= 10; i++) {
         System.out.println (numero + " x " + i + "=" + (numero * i));
     }      

          
        } catch (Exception e) {
            System.out.println("Número inválido, digite números inteiros!");
        } finally {
        scanner.close();
        }
    }
}
