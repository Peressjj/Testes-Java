// 06.12.26

// Transformando numeros decimais em inteiros

import java.util.*;

public class teste12 {
   public static void main(String[] args) {

      double num1 = 11.11;
      float num2 = 22.22f;

      int int1 = (int) num1;
      int int2 = (int) num2;

      System.out.println("Numero double: " + num1);
      System.out.println("Numero float: " + num2);

      System.out.println("Numero inteiro 1: " + int1);
      System.out.println("Numero inteiro 2: " + int2);

      float num3 = 19.75f;
      int int3 = (int) Math.round(num3);

      System.out.println("Numero 3: " + num3);
      System.out.println("Numero inteiro 3: " + int3);




   }
}