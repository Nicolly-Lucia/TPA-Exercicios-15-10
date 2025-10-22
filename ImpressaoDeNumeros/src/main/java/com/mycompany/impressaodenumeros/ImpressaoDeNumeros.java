/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.impressaodenumeros;

/**
 *
 * @author FATEC ZONA LESTE
 */
import java.util.Scanner;
public class ImpressaoDeNumeros {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
try {
        System.out.print("Digite um número de 1 a 100 para pular: ");
        int pulo = scanner.nextInt();
        
        System.out.println("Contagem de 1 a 100, pulando de " + pulo + " em " + pulo + ":");
        for(int i = 1; i <= 100; i += pulo) {
            System.out.println(i);
    }      

          
        } catch (Exception e) {
            System.out.println("Número inválido, digite números inteiros!");
        } finally {
        scanner.close();
        }
    }
}