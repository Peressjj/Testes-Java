// 14.12.26

/**
 * Métodos: função verificadora de numeros pares ou ímpares
 */

import java.util.*;

public class teste33 {
   public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);

      System.out.println("Insira um número: ");

      int numero = sc.nextInt();

      System.out.println("Numero par: " + ehpar(numero));








      sc.close();
   }

   static boolean ehpar(int n) {

      double ndb = (double) n;

      if (ndb % 2 == 0) {
         return true;
      } else {
         return false;
      }
   }
}