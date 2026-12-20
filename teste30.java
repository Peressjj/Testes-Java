// 13.12.26

/**
 * Construtores / this
 */

public class teste30 {
   public static void main(String[] args) {

      Funcionario[] equipe = new Funcionario[1];

      equipe[0] = new Funcionario();

      System.out.println("Funcionario: " + equipe[0].nome);
      System.out.println("Salário: R$" + equipe[0].salario);













   } 
}

class Funcionario {
   String nome;
   double salario;
}