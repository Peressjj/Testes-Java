// 17.12.26

/**
 * Constantes 
 */

// Modificador FINAL: palavra chave em JAVA para declarar uma constante

import java.util.*;

public class teste38 {

   static final double PI = 3.14; // valor imutável no código

   public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);

      System.out.print("Insira o valor do raio: ");
      double raio = sc.nextDouble();

      System.out.println("Área: " + calculaArea(raio));










      sc.close();
   }

   static double calculaArea(double r) {
      return PI * (r * r);
   } 
}