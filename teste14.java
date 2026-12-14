// 06.12.26

// Scanner para calculadora de média de notas

import java.util.*;

public class teste14 {
   public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);

      double[] notas = new double[2];

      for (int i = 0; i < notas.length; i++) {
         System.out.println("Insira a nota " + (i + 1));
         notas[i] = sc.nextDouble();
         System.out.println("Nota[" + (i + 1) + "] = " + notas[i]);
      }

      System.out.println("Média final: " + ((notas[0] + notas[1]) / 2));
      
      double media = 0.0;
      
      for (int i = 0; i < notas.length; i++) {
         media += notas[i];
      }

      if (media >= 60) {
         System.out.println("Aluno aprovado!");
      } else if (media < 60) {
         System.out.println("Aluno reprovado!");
      } else {
         System.out.println("ERRO!");
      }






      sc.close();
   }
}