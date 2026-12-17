// 11.12.26

/**
 * métodos
 */

public class teste23 {
   public static void main(String[] args) {

      Pessoa p1 = new Pessoa();

      p1.name = "Peres";
      p1.years = 20;
      p1.programer = true;
      p1.height = 1.80;

      chamada(p1);
   }

   static void chamada(Pessoa p1) {
      System.out.println("Olá, sou " + p1.name + ", tenho " + p1.years + " anos de idade e " + p1.height + " de altura.");
   }
}

class Pessoa {
   String name;
   int years;
   boolean programer;
   double height;
}