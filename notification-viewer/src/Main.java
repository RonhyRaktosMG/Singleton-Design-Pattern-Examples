import notification.*;
import ui.*;

public class Main {
    public static void main(String[] args) {
        // Add notifications example
        NotificationManager manager = NotificationManager.getInstance();
        manager.addNotification("Alerte Ronhy Raktos");
        manager.addNotification("Mise à jour");
        manager.addNotification("Devoir terminé");


        javax.swing.SwingUtilities.invokeLater(() -> {
            MainWindow mainWindow = new MainWindow();
        });
    }
}
