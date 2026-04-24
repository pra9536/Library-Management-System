import ui.MainDashboard;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Run GUI on Event Dispatch Thread (Best Practice for Swing)
        SwingUtilities.invokeLater(() -> {
            new MainDashboard();
        });
    }
}
