// 20.12.26

/**
 * Classes Wrapper
 */

/* Classes wrapper cria um objeto ao invés de guardar apenas o valor de uma variável 
como fazem os tipos primitivos;
   Esse objeto já é criado com seus próprios métodos, cada classe wrapper tem seus 
próprios métodos dependendo do tipo da classe; */

public class teste43 {
   public static void main(String[] args) {

      Integer a = 1000;

      System.out.println("Integer a = " + a);
      System.out.println("A - byteValue = " + a.byteValue());
      System.out.println("A - hashCode = " + a.hashCode());
      System.out.println("A - intValue = " + a.intValue());
      System.out.println("A - TYPE = " + Integer.TYPE);
      System.out.println("A - signum = " + Integer.signum(a));
 
      Integer x = 1000;
      Integer y = 127;
      System.out.println(x == y);
      System.out.println(x.equals(y));

      System.out.println("\n\na + x");
      System.out.println(a == x);






   }




}