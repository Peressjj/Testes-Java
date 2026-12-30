// 19.12.26

/**
 * métodos estáticos: função de conversão de graus célcios para fahrenheit
 */

import java.util.*;

public class teste40 {
   public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);

      System.out.print("Insira o valor: ");

      double celcios = sc.nextDouble();

      System.out.println("Fahrenheit: " + conversor(celcios));











      sc.close();
   }

      public static double conversor(double c) {
         return ((c * 9) / 5) + 32;
      }

}