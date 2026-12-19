// 13.12.26

/**
 *  Construtores / this
 */

public class teste26 {
   public static void main(String[] args) {

      Carro[] Carros = new Carro[3];

      Carros[0] = new Carro("Focus", "Ford", 2010, 2.0);
      Carros[1] = new Carro("Civic", "Honda", 2011, 1.8);
      Carros[2] = new Carro("L200", "Mitsubishi", 2022, 3.5);

      System.out.println("LISTA DE CARROS:\n");
      for (int i = 0; i < Carros.length; i++) {
         System.out.println("Nome: " + Carros[i].nome);
         System.out.println("Marca: " + Carros[i].marca);
         System.out.println("Ano: " + Carros[i].ano);
         System.out.println("Motor: " + Carros[i].motor + "\n");
      }













   }
}

class Carro {
   String nome;
   String marca;
   int ano;
   double motor;

   Carro(String nome, String marca, int ano, double motor) {
      this.nome = nome;
      this.marca = marca;
      this.ano = ano;
      this.motor = motor;
   }
}