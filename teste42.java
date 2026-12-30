// 19.12.26

/*
 * Atributos estáticos de classes  
 */

public class teste42 {
   public static void main(String[] args) {

      Carro[] carros = new Carro[3];

      carros[0] = new Carro("Ka", 2010);
      carros[1] = new Carro("Focus", 2009);
      carros[2] = new Carro("Fiesta", 2016);
      // marca = static
      // Valor do atributo é compartilhado entre todos os objetos

      apresentar(carros);     











   }

   private static class Carro {
      String nome;
      int ano;
      static String marca = "ford";

      Carro(String nome, int ano) {
         this.nome = nome;
         this.ano = ano;
      }
   }

   static void apresentar(Carro[] c) {
      for (int i = 0; i < c.length; i++) {
         System.out.println("\nNome: " + c[i].nome);
         System.out.println("Ano: " + c[i].ano);
         System.out.println("Marca: " + c.marca);
      }
   }
}