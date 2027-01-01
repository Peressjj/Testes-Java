// 23.12.26

/**
 * passagem de valores
 */

public class teste50 {
   public static void main(String[] args) {

      int x = 10;
      muda(x);
      System.out.println("Fora: " + x);

   }
   
   static void muda(int n) {
      n = 99;
      System.out.println("dentro: " + n);
   }

}