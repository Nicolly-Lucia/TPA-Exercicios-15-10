
package com.mycompany.numeros1a30excetomultiplosde4;

public class Numeros1a30ExcetoMultiplosDe4 {
    
      try {    
            System.out.println("Números de 1 a 30 (exceto múltiplos de 4):");

            for (int i = 1; i <= 30; i++) {
                if (i % 4 == 0) {
                    continue; // Pula os múltiplos de 4
                }
                System.out.print(i + " ");
            }

            System.out.println();
        } catch (Exception e) {
            System.out.println("Número inválido, digite números inteiros!");
        } finally {
        }
    }
