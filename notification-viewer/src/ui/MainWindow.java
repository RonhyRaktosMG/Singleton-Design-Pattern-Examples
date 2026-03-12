package ui;

import javax.swing.*;
import java.awt.*;

import ui.widgets.*;

public class MainWindow extends JFrame {
    private JPanel mainPanel;
    

    public MainWindow() {
        setTitle("Notification Viewer App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        NotificationViewerWidget viewerWidget = new NotificationViewerWidget();
        mainPanel.add(viewerWidget, BorderLayout.EAST);

        setContentPane(mainPanel);

        setPreferredSize(new Dimension(600, 400));
        setLocationRelativeTo(null);
        pack();
        setVisible(true);
    }

}
