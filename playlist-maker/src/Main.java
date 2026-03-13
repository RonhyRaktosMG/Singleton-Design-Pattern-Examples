import playlist.*;
import ui.*;

public class Main {
    public static void main(String[] args) {
        // Add notifications example
        PlaylistManager manager = PlaylistManager.getInstance();
        manager.add("Mahaleo", "Jamba");
        manager.add("Lala", "Tsara");
        manager.add("ok", "SI");


        javax.swing.SwingUtilities.invokeLater(() -> {
            new MainWindow();
        });
    }
}
