// 06.12.26

import java.util.*;

public class teste16 {
   public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);
      
      int[] numeros = new int[2];

      for (int i = 0; i < numeros.length; i++) {
         System.out.println("Insira o número " + (i + 1));
         numeros[i] = sc.nextInt();
         System.out.println("Numero[" + (i + 1) + "] = " + numeros[i]);
      }

      System.out.println("Soma: " + numeros[0] + "+" + numeros[1] + "=" + (numeros[0] + numeros[1]));
      System.out.println("Subtração: " + numeros[0] + "-" + numeros[1] + "=" + (numeros[0] - numeros[1]));
      System.out.println("Multiplicação: " + numeros[0] + "x" + numeros[1] + "=" + (numeros[0] * numeros[1]));
      System.out.println("Divisão: " + numeros[0] + "/" + numeros[1] + "=" + (numeros[0] / numeros[1]));












      sc.close();
   }
}