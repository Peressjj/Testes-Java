// 11.12.26

/**
 * Menu simples
 */

import java.util.*;

public class Teste24 {
   public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);
      Opcoes opcao = null;

      while (opcao != Opcoes.SAIR) {
         menu();
         int numero = sc.nextInt();

         // values() devolve [SAIR, OPCAO1, ...]; o número é a posição nesse array
         if (numero < 0 || numero >= Opcoes.values().length) {
            System.out.println("Erro!\n");
            continue; // volta ao início do while
         }

         opcao = Opcoes.values()[numero];

         switch (opcao) {
            case SAIR:
               System.out.println("Saindo!");
            break;

            case OPCAO1:
               reagir(numero);
            break;

            case OPCAO2:
               reagir(numero);
            break;

            case OPCAO3:
               reagir(numero);
            break;

            case OPCAO4:
               reagir(numero);
            break;
         }
      }

      System.out.println("Programa encerrado!");
      sc.close();
   }

   static void menu() { 
      System.out.println("----------------------------------------");
      System.out.println("                 Menu:                  ");
      System.out.println("                                        ");
      System.out.println("    0 - Sair.                           ");
      System.out.println("    1 - Opcao 1.                        ");
      System.out.println("    2 - Opcao 2.                        ");
      System.out.println("    3 - Opcao 3.                        ");
      System.out.println("    4 - Opcao 4.                        ");
      System.out.println("                                        ");
      System.out.println("----------------------------------------");
   }

   static void reagir(int op) {
      System.out.println("\nOpcao selecionada: " + op + "\n");
   }
}

enum Opcoes {
   SAIR, OPCAO1, OPCAO2, OPCAO3, OPCAO4
}
