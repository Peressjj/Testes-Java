// 16.12.26

/**
 * Garbage collector
 */

public class teste37 {
   public static void main(String[] args) {

      Integer a = 10;
      Integer b = a;
      Integer c = 10;

      System.out.println("A = " + a);
      System.out.println("B = " + b);
      System.out.println("C = " + c);

      a =  null;

      System.out.println("\n2:");
      System.out.println("A = " + a);
      System.out.println("B = " + b);
      System.out.println("C = " + c);

      b = a;
      c = b;

      System.out.println("\n3:");
      System.out.println("A = " + a);
      System.out.println("B = " + b);
      System.out.println("C = " + c);








   }
}