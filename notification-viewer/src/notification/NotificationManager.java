package notification;

import java.util.List;
import java.util.ArrayList;;

public class NotificationManager {
    private static NotificationManager instance;
    private List<String> notifications;

    private NotificationManager() {
        notifications = new ArrayList<>();
    }

    public static NotificationManager getInstance() {
        if (instance == null) {
            instance = new NotificationManager();
        }
        return instance;
    }

    public List<String> getNotification() {
        return notifications;
    }

    public void addNotification(String message) {
        notifications.add(message);
    }
}
