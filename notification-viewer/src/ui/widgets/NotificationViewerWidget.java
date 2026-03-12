package ui.widgets;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import notification.*;

public class NotificationViewerWidget extends JPanel {
    private JTextArea notificationArea;

    public NotificationViewerWidget() {

        notificationArea = new JTextArea();
        notificationArea.setEditable(false);
        add(new JScrollPane(notificationArea), BorderLayout.CENTER);

        setPreferredSize(new Dimension(200, 32000));

        // Load existing notifications
        loadNotifications();
    }

    private void loadNotifications() {
        NotificationManager manager = NotificationManager.getInstance();
        List<String> notifications = manager.getNotification();
        
        for (int i = 0; i < notifications.size(); i++) {
            notificationArea.append(notifications.get(i) + "\n");
        }
    }
    
}
