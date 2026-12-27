// 16.12.26

/**
 * métodos: função que cria sequencia numerica
 */

import java.util.*;

public class teste36 {
   public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);

      System.out.print("Insira um número: ");
      int num = sc.nextInt();

      int[] posicao = criarSequencia(num);

      for (int i = 0; i < posicao.length; i++) {
         System.out.println(posicao[i]);
      }









      sc.close();
   }

   static int[] criarSequencia(int n) {
   int[] posicao = new int[n];
   for (int i = 0; i < n; i++) {
      posicao[i] = i + 1;
   }
      return posicao;   
   }

}