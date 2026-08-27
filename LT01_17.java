import javax.swing.JOptionPane;
public class LT01_17{
    public static void main(String args[]){
        int tempo,velocidade,km,litros_gastos;
        tempo = Integer.parseInt(JOptionPane.showInputDialog("Digite o tempo do percurso: "));
        velocidade = Integer.parseInt(JOptionPane.showInputDialog("Digite a velocidade média: "));
        km = (tempo*velocidade);
        litros_gastos = (km/12);
        JOptionPane.showMessageDialog(null,"A quantidade de litros gastos foi de: "+litros_gastos);
    }
}
