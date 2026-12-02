import javax.swing.*;
import java.awt.*;

public class GridLayoutTeste {
    public static void main(String[]args){
        JFrame janela = new JFrame("GridLayout");
        janela.setLayout(new GridLayout(4,2));

        janela.add(new JLabel("Nome: "));
        janela.add(new JTextField());
        janela.add(new JLabel("Idade: "));
        janela.add(new JTextField());
        janela.add(new JButton("Limpar "));
        janela.add(new JButton("Salvar"));

        JButton btn = new JButton("Clique aqui");
        JLabel lbl = new JLabel();
        janela.add(btn);
        janela.add(lbl);

        btn.addActionListener(new AcaoClique(lbl));

        janela.setSize(300,150);
        janela.setVisible(true);

    }
}
