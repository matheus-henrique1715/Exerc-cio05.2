package view;
import javax.swing.JOptionPane;

import controller.Operacao;
public class Principal {

	public static void main(String[] args) {
		Operacao operacao = new Operacao();
		int x, y;
		x = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de x; "));
		y = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de y: "));
		System.out.println("O MDC de " + x + " e " + y + " é " + operacao.mdc(x, y));
	}
}
