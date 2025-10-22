/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.cronometro;

/**
 *
 * @author FATEC ZONA LESTE
 */
   import java.util.Scanner;

public class Cronometro {

    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Digite até qual numero o cronometro deve chegar: ");
            int NumeroSolicitado = scanner.nextInt();

            System.out.println("Cronometro:");
            for (int i = 0; i <= NumeroSolicitado; i++) {
                System.out.println(i + " segundos");
            }

          } catch (Exception e) {
            System.out.println("Número inválido, digite números inteiros!");
        } finally {
        scanner.close();
        }
    }
}
