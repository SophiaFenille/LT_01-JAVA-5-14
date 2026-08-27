import javax.swing.JOptionPane;
public class LT01_07{
    public static void main (String args[]){
        int C,L,A,V;
        C = Integer.parseInt(JOptionPane.showInputDialog("Escreva o valor de C: "));
        L = Integer.parseInt(JOptionPane.showInputDialog("Escreva o valor de L: "));
        A = Integer.parseInt(JOptionPane.showInputDialog("Escreva o valor de A: "));
        V = (C*L*A);
        JOptionPane.showMessageDialog(null,"O valor de V é: "+V);
    }
}