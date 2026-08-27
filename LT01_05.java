import javax.swing.JOptionPane;
public class LT01_05{
    public static void main (String args[]){
        int A,B,C,Delta,X1,X2;
        A = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de A: "));
        B = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de B: "));
        C = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de C: "));
        Delta = ((B*B)-(4*A*C));
        X1 = (int) ((-B + Math.sqrt(Delta)/(2*A)));
        X2 = (int) ((-B - Math.sqrt(Delta)/(2*A)));
        JOptionPane.showMessageDialog(null,"O valor de X1 é: " + X1);
        JOptionPane.showMessageDialog(null,"O valor de X2 é: " + X2);
    }
}
