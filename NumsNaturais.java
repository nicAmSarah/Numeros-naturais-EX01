package numerosNaturais;

import javax.swing.JOptionPane;

public class NumsNaturais{

	public static void main(String[] args) {
		int n = Integer.parseInt(JOptionPane.showInputDialog(null,"Digite um numero:"));
        int resultado = somatoria(n);
        JOptionPane.showMessageDialog(null, resultado);
	}
		
	public static int somatoria(int n) {
		if (n <= 0) {
			return 0;
		}
		return n + somatoria(n - 1);
	}
}
