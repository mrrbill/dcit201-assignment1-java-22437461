// Name: Enoch Bill Berko
// Student ID: 22437461
// Question 4: Abstraction (Student Notification Service)
public class PushNotification extends Notification {

    // Constructor
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    // Return channel
    @Override
    public String getChannel() {
        return "Push Notification";
    }

    // Validate device token
    @Override
    public boolean isValidRecipient() {

        String recipient = getRecipient();

        return recipient != null
                && recipient.startsWith("tok_")
                && recipient.length() >= 12;
    }

    // Push notifications are free
    @Override
    public double getCost() {
        return 0.0;
    }
}