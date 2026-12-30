package JInterface;

import javax.swing.BorderFactory;
import javax.swing.JPanel;
import javax.swing.border.TitledBorder;
import java.awt.Font;

public class TitledPanel extends JPanel{
    public TitledPanel(String title){
        super();
        TitledBorder border = BorderFactory.createTitledBorder(title);
        border.setTitleFont(new Font("Arial", Font.PLAIN, 16));
        setBorder(border);
    }
    public TitledPanel(String title, int w, int h){
        super();
        TitledBorder border = BorderFactory.createTitledBorder(title);
        border.setTitleFont(new Font("Arial", Font.PLAIN, 16));
        setBorder(border);
        setSize(w,h);
    }
}

