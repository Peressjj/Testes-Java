// 06.12.26

// verificador de idade

import java.util.*;

public class teste15 {
   public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);
      boolean deMaior = true;

      System.out.println("Insira seu nome: ");
      String nome = sc.nextLine();

      System.out.println(nome + ", insira sua idade:");
      int idade = sc.nextInt();

      if (idade >= 18) {
         deMaior = true;
         System.out.println(nome + ", vc é maior de idade;");
      } else if (idade < 18) {
         deMaior = false;
         System.out.println(nome + ", vc é menor de idade;");
      } else {
         System.out.println("ERRO!");
      }

      System.out.println("De maior: " + deMaior);


      sc.close();
   }
}