// 22.12.26

/**
 * Conversão estática
 */

import java.util.*;

public class teste47 {
   public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);

      System.out.println("Insira quantos anos voce terá ano que vem");

      String resposta = sc.nextLine();

      System.out.println("Resposta: " + resposta);

      int resp = Integer.parseInt(resposta);

      System.out.println("Voce tem " + (resp - 1) + " anos");










      sc.close();
   }
}