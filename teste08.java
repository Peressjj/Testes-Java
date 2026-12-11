// 06.12.26

// scanner 

import java.util.*;

public class teste08 {
public static void main(String[] args) {

   Scanner sc = new Scanner(System.in);

   System.out.println("Insira seu nome:");
   String nome = sc.nextLine();

   System.out.println("Insira sua idade:");
   int idade = sc.nextInt();

   System.out.println("Ola " + nome + ", vc tem " + idade + " anos!");







   sc.close();
}
}