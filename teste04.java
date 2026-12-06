// 06.12.26

// Array de strings e array de inteiros

import java.util.*;

public class teste04 {
   public static void main(String[] args) {

   String[] nomes = new String[20];

   nomes[0] = "P. Lima";
   nomes[1] = "Lucini";
   nomes[2] = "M. Vieira";
   nomes[3] = "Israel";
   nomes[4] = "Arruda";
   nomes[5] = "Pedro";
   nomes[6] = "Calebi";
   nomes[7] = "Rodrigues";
   nomes[8] = "Igor França";
   nomes[9] = "Neto";
   nomes[10] = "Jefferson";
   nomes[11] = "Pacheco";
   nomes[12] = "Peres";
   nomes[13] = "H. Thomsen";
   nomes[14] = "Souza";
   nomes[15] = "Marques";
   nomes[16] = "Beuron";
   nomes[17] = "Rios";

   System.out.print("Lista de nomes:\n");
   for (int i = 0; i < 20; i++) {
      System.out.print("Nome[" + (i + 1) + "] = " + nomes[i] + "\n");
   }


   int[] numeros = new int[10];

   for (int i = 0; i < 10; i++) {
      numeros[i] = (i + 1) * 10;
      System.out.print("Numeros[" + numeros[i] + "]\n");
   }


   }
}