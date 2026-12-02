import javax.swing.*;
import java.awt.*;

public class Calculadora {
    public static void main(String[]args){
        JFrame  janela = new JFrame("Calculadora");
        JTextField txtA = new JTextField(5);
        JTextField txtB = new JTextField(5);
        JButton btnSomar = new JButton("Somar");
        JLabel lblRes = new JLabel("= ?");

        janela.setLayout(new FlowLayout());
        janela.add(txtA);
        janela.add(new JLabel("+"));
        janela.add(txtB);
        janela.add(lblRes);
        janela.add(btnSomar);

        AcaoSomar acao = new AcaoSomar(txtA,txtB,lblRes);
        btnSomar.addActionListener(acao);

        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setSize(380,100);
        janela.setVisible(true);
    }
}
