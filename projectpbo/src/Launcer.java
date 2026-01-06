import javax.swing.SwingUtilities;


public class Launcer {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Frame().setVisible(true));
    }
}