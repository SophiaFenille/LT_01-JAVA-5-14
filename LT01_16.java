import javax.swing.JOptionPane;
public class LT01_16{
    public static void main(String args[]){
        int horas,valor_hora,perc_desc,dependentes,sal_bruto,desconto,sal_liq;
        horas = Integer.parseInt(JOptionPane.showInputDialog("Digite as horas trabalhadas: "));
        valor_hora = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor por hora: "));
        perc_desc = Integer.parseInt(JOptionPane.showInputDialog("Digite o percentual de desconto: "));
        dependentes = Integer.parseInt(JOptionPane.showInputDialog("Digite a quantidade de dependentes: "));
        sal_bruto = (horas*valor_hora);
        desconto = (sal_bruto*(perc_desc/100));
        sal_liq = (sal_bruto-desconto); 
        sal_liq = (sal_liq+(dependentes*100));
        JOptionPane.showMessageDialog(null,"O valor liquido é: "+sal_liq);
    }
}