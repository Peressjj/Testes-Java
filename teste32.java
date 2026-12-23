// 14.12.26

/**
 * Métodos: função que retorna o dobro do numero inserido
 */

import java.util.*;

public class teste32 {
   public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);

      System.out.println("Insira um número: ");

      int numero = sc.nextInt();

      System.out.println("Dobro: " + dobro(numero));








      
      sc.close();
   }

   static int dobro(int n) {
      return n * 2;
   }


}
