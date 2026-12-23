// 13.12.26

/**
 * Construtores / this
 */

// Formar diferentes de usar construtores

public class teste31 {
   public static void main(String[] args) {

      Camiseta[] camisetas = new Camiseta[2];

      camisetas[0] = new Camiseta();

      System.out.println("Camisetas:");
      for (int i = 0; i < camisetas.length; i++) {
         System.out.println("Camiseta[" + (i + 1) + "]");
         System.out.println("Cor: " + camisetas[i].cor);
         System.out.println("Tamanho: " + camisetas[i].tamanho);
      }










   }
}

class Camiseta {
   String cor;
   String tamanho;

   // COMPLETO: o único que faz as atribuições
   Camiseta(String cor, String tamanho) {
      this.cor = cor;
      this.tamanho = tamanho;
   }

   // ATALHO: só sei a cor
   Camiseta(String cor) {
      this(cor, "M");
   }

   // ATALHO: não sei nada
   Camiseta() {
      this("Branca");
   }
}