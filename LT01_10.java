import javax.swing.JOptionPane;
public class LT01_10{
    public static void main(String args[]){
        int V1,V2,D;
        V1 = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro valor: "));
        V2 = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo valor: "));
        D = (V1-V2);
        JOptionPane.showMessageDialog(null,"A diferença de valores é: "+ D);
    }
}