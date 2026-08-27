import javax.swing.JOptionPane;
public class LT01_11{
    public static void main(String args[]){
        int R;
        float C;
        R = Integer.parseInt(JOptionPane.showInputDialog("Digite o raio da circunferncia: "));
        C = (2*3.14f*R);
        JOptionPane.showMessageDialog(null,"O valor do cumprimento é: "+ C);
    }
}