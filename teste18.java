// 10.12.26

// Objetos
// Array de objetos
// Atributos de array de objetos

import java.util.*;

public class teste18 {
   public static void main(String[] args) {

      Pessoa pessoas[] = new Pessoa[5];

      pessoas[0] = new Pessoa();
      pessoas[1] = new Pessoa();
      pessoas[2] = new Pessoa();
      pessoas[3] = new Pessoa();
      pessoas[4] = new Pessoa();

      pessoas[0].name = "Joao Peres";
      pessoas[0].years = 20;
      pessoas[0].height = 1.79;
      pessoas[0].programer = true;

      pessoas[1].name = "Jhonny Peres";
      pessoas[1].years = 42;
      pessoas[1].height = 1.80;
      pessoas[1].programer = false;

      pessoas[2].name = "Lidiane dos Santos";
      pessoas[2].years = 37;
      pessoas[2].height = 1.68;
      pessoas[2].programer = false;

      pessoas[3].name = "Luiz Peres";
      pessoas[3].years = 17;
      pessoas[3].height = 1.75;
      pessoas[3].programer = false;

      pessoas[4].name = "Larissa Peres";
      pessoas[4].years = 11;
      pessoas[4].height = 1.58;
      pessoas[4].programer = false;

      for (int i = 0; i < pessoas.length; i++) {
         System.out.println("Name: " + pessoas[i].name);
         System.out.println("Years: " + pessoas[i].years);
         System.out.println("Height: " + pessoas[i].height + "m");
         System.out.println("Programer: " + pessoas[i].programer + "\n");
      }








   }
}

class Pessoa {
   String name;
   int years;
   double height;
   boolean programer;
}
