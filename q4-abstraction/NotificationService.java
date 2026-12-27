// Name: Enoch Bill Berko
// Student ID: 22437461
// Question 4: Abstraction (Student Notification Service)
import java.util.ArrayList;
import java.util.List;

public class NotificationService {

    // List of notifications
    private List<Notification> notifications;

    // Constructor
    public NotificationService() {

        notifications = new ArrayList<>();
    }

    // Add notification
    public void add(Notification notification) {

        notifications.add(notification);
    }

    // Send all notifications
    public double sendAll() {

        double totalCost = 0;

        System.out.println("===== SENDING NOTIFICATIONS =====");

        for (Notification notification : notifications) {

            System.out.println(notification.send());

            if (notification.isValidRecipient()) {

                totalCost += notification.getCost();
            }
        }

        return totalCost;
    }

    // Schedule valid notifications that implement Schedulable
    public void scheduleAll(String dateTime) {

        System.out.println("\n===== SCHEDULING NOTIFICATIONS =====");

        for (Notification notification : notifications) {

            if (notification.isValidRecipient()
                    && notification instanceof Schedulable schedulable) {

                System.out.println(
                    schedulable.schedule(dateTime)
                );
            }
        }
    }
}