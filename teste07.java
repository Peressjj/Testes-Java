// 06.12.26

// Scanner (scanf do java)

import java.util.*;

public class teste07 {
public static void main(String[] args) {
      
   Scanner sc = new Scanner(System.in); // Criar o scanner
      
   System.out.println("Digide sua idade:");

   int idade = sc.nextInt(); // leitura

   System.out.println("Voce tem " + idade + " anos.");



   sc.close();
}
}