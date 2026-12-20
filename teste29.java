// 13.12.26

/**
 * Construtores / this
 */

public class teste29 {
   public static void main(String[] args) {

      Aluno[] Alunos = new Aluno[5];

      Alunos[0] = new Aluno("Aluno 1", 11, 11.11);
      Alunos[1] = new Aluno("Aluno 2", 22, 22.22);
      Alunos[2] = new Aluno("Aluno 3", 33, 33.33);
      Alunos[3] = new Aluno("Aluno 4", 44, 44.44);
      Alunos[4] = new Aluno("Aluno 5", 55, 55.55);

      System.out.println("Lista de alunos:\n");
      for (int i = 0; i < Alunos.length; i++) {
         System.out.println("Aluno[" + (i + 1) + "]");
         System.out.println("Nome: " + Alunos[i].nome);
         System.out.println("Idade: " + Alunos[i].idade);
         System.out.println("Nota: " + Alunos[i].nota + "\n");
      }







   }
}

class Aluno {
   String nome;
   int idade;
   double nota;

   Aluno(String nome, int idade, double nota) {
      this.nome = nome;
      this.idade = idade;
      this.nota = nota;
   }
}