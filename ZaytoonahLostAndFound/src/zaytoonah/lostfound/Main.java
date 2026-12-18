package zaytoonah.lostfound;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import zaytoonah.lostfound.ui.LoginRegisterFrame;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new LoginRegisterFrame().setVisible(true);
            }
        });
    }
}
