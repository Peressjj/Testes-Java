// 13.12.26

/**
 * Construtores / this
 */

public class teste25 {
   public static void main(String[] args) {

      Livro[] livros = new Livro[2];

      livros[0] = new Livro("Pinóquio", 150);
      livros[1] = new Livro("Prova de fogo", 250);

      for (int i = 0; i < livros.length; i++) {
         System.out.println("Livro " + i + "\n");
         System.out.println("Nome: " + livros[i].nome);
         System.out.println("Páginas: " + livros[i].paginas);
      }




      
   }
}

class Livro {
   String nome;
   int paginas;

   Livro(String nome, int paginas) {
      this.nome = nome;
      this.paginas = paginas;
   }
}