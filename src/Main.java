import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(
                    UIManager.getSystemLookAndFeelClassName()
                );
            } catch (Exception exception) {
                System.err.println("Using default Java look and feel.");
            }

            RegistrationGUI application = new RegistrationGUI();
            application.setVisible(true);
        });
    }
}
