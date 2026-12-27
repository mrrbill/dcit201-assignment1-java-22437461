// Name: Enoch Bill Berko
// Student ID: 22437461
// Question 4: Abstraction (Student Notification Service)
public class EmailNotification extends Notification
        implements Schedulable {

    // Constructor
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    // Return channel
    @Override
    public String getChannel() {
        return "Email";
    }

    // Validate email address
    @Override
    public boolean isValidRecipient() {

        String recipient = getRecipient();

        if (recipient == null) {
            return false;
        }

        int atPosition = recipient.indexOf('@');

        int dotPosition = recipient.indexOf('.', atPosition + 1);

        return atPosition > 0 && dotPosition > atPosition + 1
                && dotPosition < recipient.length() - 1;
    }

    // Email is free
    @Override
    public double getCost() {
        return 0.0;
    }

    // Schedule email
    @Override
    public String schedule(String dateTime) {

        return "Email scheduled for " + dateTime;
    }
}