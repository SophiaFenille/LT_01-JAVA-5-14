import javax.swing.JOptionPane;
public class LT01_12{
    public static void main(String args[]){
        int nascimento,ano,idade,F;
        nascimento = Integer.parseInt(JOptionPane.showInputDialog("Digite o ano de nascimento: "));
        ano = Integer.parseInt(JOptionPane.showInputDialog("Digite o ano atual: "));
        idade = (ano-nascimento);
        F = (idade +17);
        JOptionPane.showMessageDialog(null,"A idade atual é: "+ idade);
        JOptionPane.showMessageDialog(null,"A idade daqui a 17 anos é: "+F);
    }
}
