// 22.12.26

/**
 * Conversão estática
 */

import java.util.*;

public class teste48 {
   public static void main(String[] args) {

      Scanner scan = new Scanner(System.in);

      System.out.print("Insira o preço do produto: ");
      String resp1 = scan.nextLine();

      System.out.print("Insira a quantidade desejada: ");
      String resp2 = scan.nextLine();

      System.out.print("Preço final: ");

      double num1 = Double.parseDouble(resp1);
      int num2 = Integer.parseInt(resp2);

      System.out.println(num1 * num2);










      scan.close();
   }
}