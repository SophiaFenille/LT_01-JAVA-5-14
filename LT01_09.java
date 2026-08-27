import javax.swing.JOptionPane;
public class LT01_09{
    public static void main (String args[]){
        int V1,V2,soma;
        V1 = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor 1: "));
        V2 = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor 2: "));
        soma = (V1 + V2);
        JOptionPane.showMessageDialog(null,"O valor da soma é: "+ soma);
    }
}