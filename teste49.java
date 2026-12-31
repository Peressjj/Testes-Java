// 22.12.26

/**
 * Conversão estática
 */

public class teste49 {
   public static void main(String[] args) {

      String[] valores = {"10", "banana", "25", "7.5", "8"};

      System.out.println("Lista 1: ");
      for (int i = 0; i < valores.length; i++) {
         System.out.println("Valores[" + i + "] = " + valores[i]);
      }
      
      int numeros[] = new int [valores.length];

      System.out.println("\nLista 2: ");
      for (int i = 0; i < valores.length; i++) {
         try {
            numeros[i] = Integer.parseInt(valores[i]);
         } catch (NumberFormatException e) {
            continue;
         }

         System.out.println("numeros[" + i + "] = " + numeros[i]);
      }
















   }
}