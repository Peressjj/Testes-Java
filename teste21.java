// 11.12.26

// Funções

import java.util.*;

public class teste21 {
   public static void main(String[] srgs) {

      Scanner sc = new Scanner(System.in);

      System.out.println("Insira o valor de A:");
      int a = sc.nextInt();
      System.out.println("A = " + a);

      System.out.println("\nInsira o valor de B:");
      int b = sc.nextInt();
      System.out.println("B = " + b);

      System.out.println("Soma: " + somar(a, b));







      sc.close();
   }

   static int somar(int a, int b) {
      return a + b;
   }

}
