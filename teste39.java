// 17.12.26

/**
 * Constantes
 */

import java.util.*;

public class teste39 {

   static final double DESCONTO_VIP = 0.15;
   static final double FRETE_FIXO = 20.0;
   static final double FRETE_GRATIS_ACIMA = 200.0;

   public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);
      int opcao = -1;
      double valor;

      while (opcao != 0) {
         menu();
         opcao = sc.nextInt();

         switch (opcao) {
            case 0:
               System.out.println("Saindo!");
            break;
         
            case 1:
               valor = sc.nextDouble();
               valorFinal(valor);
            break;

            default:
               System.out.println("ERRO!");
            break;
         }
      }










      sc.close();
   }

   static void menu() {
      System.out.println("-----------------------------");
      System.out.println("|                           |");
      System.out.println("|    0 - SAIR.              |");
      System.out.println("|                           |");
      System.out.println("|    1 - Inserir valor.     |");
      System.out.println("|                           |");
      System.out.println("-----------------------------");
   }

   static double valorFinal(double v) {
      if (v >= FRETE_GRATIS_ACIMA) {
         v -= (v * DESCONTO_VIP);
         System.out.println("FRETE GRÁTIS");
         System.out.print("Valor final: " + v);
         return v;
      } else {
         v += FRETE_FIXO;
         System.out.println("Valor final: " + v);
         return v;
      }
   }
}