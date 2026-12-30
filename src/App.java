import java.awt.Frame;

import JInterface.CusButton;
import JInterface.FrameFullScreen;
import JInterface.TitledPanel;

public class App {
    public static void main(String[] args) throws Exception {
        FrameFullScreen frm = new FrameFullScreen("Manajemen Data Laptop - DLaptop");
        TitledPanel inputData = new TitledPanel("Input Data Laptop");
        CusButton btn = new CusButton("tekan");
        inputData.add(btn);
        frm.add(inputData);
        frm.add(btn);
        frm.TampilkanFrame();
    }
}
