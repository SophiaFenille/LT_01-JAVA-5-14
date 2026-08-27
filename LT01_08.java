import javax.swing.JOptionPane;
public class LT01_08{
    public static void main (String args[]){
        int D;
        float R,T;
        D = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do deposito: "));
        R = (D*0.013f);
        T = (D+R);
        JOptionPane.showMessageDialog(null,"O valor total é: "+ T);
    }
}
