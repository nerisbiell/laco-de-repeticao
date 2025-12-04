import javax.swing.JOptionPane;

public class ExercicoJOptionPane {
    public static void main(String[] args) {

        String nome = JOptionPane.showInputDialog("Digite seu nome:");
        String idadeStr = JOptionPane.showInputDialog("Digite sua idade:");

        int idade = Integer.parseInt(idadeStr);
        int idadeFutura = idade + 10;

        JOptionPane.showMessageDialog(null,
                nome + ", daqui a 10 anos você terá " + idadeFutura + " anos.");
    }
}
