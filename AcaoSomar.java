import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AcaoSomar implements ActionListener {
    private JTextField txtA,txtB;
    private JLabel lblRes;

    public AcaoSomar(JTextField a, JTextField b, JLabel r){
        txtA = a;
        txtB = b;
        lblRes = r;
    }
    public void actionPerformed(ActionEvent e){
        int x = Integer.parseInt(txtA.getText());
        int y = Integer.parseInt(txtB.getText());
        lblRes.setText("= " + (x+y));
    }
}
