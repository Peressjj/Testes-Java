// 19.12.26

/*
 * Classes publicas e privadas 
 */

public class teste41 {
   public static void main(String[] args) {

      Funcionario f1 = new Funcionario("Peres", 20, 4_000);
      
      System.out.println("Nome: " + f1.nome);
      System.out.println("Idade: " + f1.idade);
      System.out.println("Salário: R$" + f1.salario);

      apresentar(f1.nome, f1.idade, f1.salario);











   }

   public static void apresentar(String n, int i, double s) {
      System.out.print("\n\nOla, meu nome e " + n + ", ");
      System.out.print("tenho " + i + " anos e");
      System.out.println("recebo R$" + s + " de salario");
   }

   private static class Funcionario {
      String nome;
      int idade;
      double salario;
      Funcionario(String nome, int idade, double salario) {
         this.nome = nome;
         this.idade = idade;
         this.salario = salario;
      }
   }
}