// 14.12.26

/**
 * Métodos: função de indicar qual o maior número;
 */

import java.util.*;

public class teste35 {
   public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);

      int a, b;

      System.out.println("Insira o valor de a: \n");
      a = sc.nextInt();
      
      System.out.println("Insira o valor de b:");
      b = sc.nextInt();

      System.out.println("A = " + a);
      System.out.println("B = " + b);
      System.out.println("Maior = " + maior(a, b));




      sc.close();
   }

   static int maior(int a, int b) {
      return (a > b) ? a : b;
   }

}