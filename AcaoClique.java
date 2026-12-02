import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AcaoClique implements ActionListener {
    private JLabel lbl;
    public AcaoClique(JLabel lbl) {this.lbl = lbl; }
    @Override
    public void actionPerformed(ActionEvent e) {
        lbl.setText("Clicou!");
    }

}
