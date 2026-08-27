import javax.swing.JOptionPane;
public class LT01_15{
    public static void main(String args[]){
        int C1,C2;
        double H;
        C1 = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de C1: "));
        C2 = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor de C2: "));
        H = Math.sqrt((C1*C1)+(C2*C2));
        JOptionPane.showMessageDialog(null,"O valor de H é: "+ H);
    }
}