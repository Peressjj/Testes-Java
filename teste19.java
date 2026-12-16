// 10.12.26

// objetos

// import class Pessoa from teste18.java


public class teste19 {
   public static void main(String[] args) {

      Pessoa[] pessoas = new Pessoa[2]; 

      pessoas[0] = new Pessoa();
      pessoas[0].name = "Joao Peres";
      pessoas[0].years = 20;
      pessoas[0].height = 1.79;
      pessoas[0].programer = true;

      pessoas[1] = new Pessoa();
      pessoas[1].name = "Larissa Peres";
      pessoas[1].years = 11;
      pessoas[1].height = 1.58;
      pessoas[1].programer = false;      

      for (int i = 0; i < pessoas.length; i++) {
         System.out.println("Nome: " + pessoas[i].name);
      }      

















   }
}