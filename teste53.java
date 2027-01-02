// 23.12.26

/**
 * JOptiona Pane
 */

// Entrada e saída de dados

import javax.swing.*;

public class teste53 {
   public static void main(String[] args) {

      String resposta = JOptionPane.showInputDialog("Insira sua idade: ");

      int idade = Integer.parseInt(resposta);

      JOptionPane.showMessageDialog(null, "Voce tem " + idade + " anos");



   }
}