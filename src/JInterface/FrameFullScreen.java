package JInterface;

import javax.swing.JFrame;

public class FrameFullScreen extends JFrame{
     public FrameFullScreen(String title){
        setTitle(title);

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
    }

    public void TampilkanFrame(){
        setVisible(true);
    }
}
