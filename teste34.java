// 14.12.26

/**
 * Métodos: função de criar tabuada
 */

import java.util.*;

public class teste34 {
   public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);

      System.out.println("Insira um numero: \n");
      int numero = sc.nextInt();

      printtabuada(numero);

      sc.close();
   }

   static void printtabuada(int n) {
      System.out.println("Tabudada do " + n + ":");
      for (int i = 1; i < 11; i++) {
         System.out.println(n + "x" + i + "=" + (n * i));
      }
   }
}