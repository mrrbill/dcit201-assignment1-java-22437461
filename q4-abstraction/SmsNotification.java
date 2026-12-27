// Name: Enoch Bill Berko
// Student ID: 22437461
// Question 4: Abstraction (Student Notification Service)
public class SmsNotification extends Notification
        implements Schedulable {

    // Constructor
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    // Return channel
    @Override
    public String getChannel() {
        return "SMS";
    }

    // Validate phone number
    @Override
    public boolean isValidRecipient() {

        return getRecipient() != null
                && getRecipient().matches("0\\d{9}");
    }

    // Calculate SMS cost
    @Override
    public double getCost() {

        int characters = getMessage().length();

        int parts = (int) Math.ceil(characters / 160.0);

        return parts * 0.05;
    }

    // Schedule SMS
    @Override
    public String schedule(String dateTime) {

        return "SMS scheduled for " + dateTime;
    }
}