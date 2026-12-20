// 13.12.26

/**
 * Construtores / this
 */

public class teste27 {
   public static void main(String[] args) {

      Produto[] Produtos = new Produto[5];

      Produtos[0] = new Produto("Caderno", 9.99, 10);
      Produtos[1] = new Produto("Papel", 4.99, 10);
      Produtos[2] = new Produto("Lapis", 2.99, 20);
      Produtos[3] = new Produto("Borracha", 1.99, 5);
      Produtos[4] = new Produto("Apontador", 1.99, 10); 

      System.out.println("Lista de produtos: ");
      for (int i = 0; i < Produtos.length; i++) {
         System.out.println("Produto[" + i + "]");
         System.out.println("Nome: " + Produtos[i].nome);
         System.out.println("Preco: R$" + Produtos[i].preco);
         System.out.println("Quantidade: " + Produtos[i].quantidade + "\n");
      }









   }
}

class Produto {
   String nome;
   double preco;
   int quantidade;

   Produto(String nome, double preco, int quantidade) {
      this.nome = nome;
      this.preco = preco;
      this.quantidade = quantidade;
   }
}