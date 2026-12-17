// 11.12.26

/**
 * métodos
 */

import java.util.*;

public class teste22 {
   public static void main(String[] args) {

      Pessoa[] pessoas = new Pessoa[5];
      
      pessoas[0] = new Pessoa();
      pessoas[1] = new Pessoa();
      pessoas[2] = new Pessoa();
      pessoas[3] = new Pessoa();
      pessoas[4] = new Pessoa();

      int tamanho = pessoas.length;

      for (int i = 0; i < tamanho; i++) {
         pessoas[i].years = (10 * i);
         System.out.println("\nPessoa[" + i + "] = " + pessoas[i].years);
      }

      System.out.println("\n\n");
      for (int i = 0; i < tamanho; i++) {
         apresenta(i, tamanho);
      }










   }

   static void apresenta(int i, int tamanho) {

      for (int j = 0; j < tamanho; j++) {
         System.out.println("Olá, sou a pessoa " + j);
         System.out.println("Minha idade é " + (i * 10));
      }

   }
}