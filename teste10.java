// 06.12.26

// calcular ano de nascimento com idade

import java.util.Scanner;

public class teste10 {
public static void main(String[] args) {

   Scanner sc = new Scanner(System.in);

   System.out.println("Insira seu ano de aniversário e iremos advinhar sua idade:");

   int anoNasc = sc.nextInt();

   System.out.println("Voce tem " + (2026 - anoNasc) + " anos");








   sc.close();
}
}