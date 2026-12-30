package JInterface;

import javax.swing.JButton;
import java.awt.Font;

public class CusButton extends JButton{
    public CusButton(String caption){
        super(caption);
        setFont(new Font("Arial", Font.PLAIN, 20));
        setFocusPainted(false);
    }
    
    public CusButton(String caption, int wSize, int hSize){
        super(caption);
        setFont(new Font("Arial", Font.PLAIN, 20));
        setSize(wSize,hSize);
        setFocusPainted(false);
    }
}
