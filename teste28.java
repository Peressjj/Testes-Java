// 13.12.26

/**
 * Construtores / this
 */

public class teste28 {
   public static void main(String[] args) {

      ContaBancaria[] Contas = new ContaBancaria[5]; 

      Contas[0] = new ContaBancaria("Joao Peres", 2006, 4_000.00);
      Contas[1] = new ContaBancaria("Larissa Peres", 2014, 0); // Larissa
      Contas[2] = new ContaBancaria("Jhonny Peres", 1984, 120_000.0); // Jhonny
      Contas[3] = new ContaBancaria("Lidiane dos Santos", 1989, 0); // Lidiane
      Contas[4] = new ContaBancaria("Luiz", 2009, 30_000.0); // Luiz

      System.out.println("Lista de Contas: " + Contas.length);
      for (int i = 0; i < Contas.length; i++) {
         System.out.println("Conta " + (i + 1));
         System.out.println("Nome: " + Contas[i].nome);
         System.out.println("Numero da conta: " + Contas[i].numeroConta);
         System.out.println("Saldo: R$" + Contas[i].saldo + "\n");
      }











   }
}

class ContaBancaria {
   String nome;
   int numeroConta;
   double saldo;

   ContaBancaria(String nome, int numeroConta, double saldo) {
      this.nome = nome;
      this.numeroConta = numeroConta;
      this.saldo = saldo;
   }
}