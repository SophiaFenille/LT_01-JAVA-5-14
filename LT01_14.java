import javax.swing.JOptionPane;
public class LT01_14{
    public static void main(String args[]){
        int A1, A2, A3;
        A1 = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do A1: "));
        A2 = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do A2: "));
        A3 = (180-(A1+A2));
        JOptionPane.showMessageDialog(null,"O valor de A3 é: "+ A3);
    }
}