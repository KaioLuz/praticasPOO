import javax.swing.*;
import java.awt.*;

public class Layout {
    public static void main(String[]args){
        JFrame janela = new JFrame("FlowLayout");
        janela.setLayout(new FlowLayout());

        janela.add(new JButton("Um"));
        janela.add(new JButton("Dois"));
        janela.add(new JButton("Três"));
        janela.add(new JButton("Quatro"));

        janela.setSize(300,120);
        janela.setVisible(true);

    }
}
