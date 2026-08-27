import javax.swing.JOptionPane;
public class LT01_13{
    public static void main(String args[]){
        int kg, g,dias;
        kg = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor em KG: "));
        g = (kg*1000);
        dias = (g/50);
        JOptionPane.showMessageDialog(null,"Quantidade de dias: "+ dias);
    }
}