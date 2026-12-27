// Name: Enoch Bill Berko
// Student ID: 22437461
// Question 4: Abstraction (Student Notification Service)
public abstract class Notification {

    // Private final fields
    private final String recipient;
    private final String message;

    // Constructor
    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    // Getters
    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    // Abstract methods
    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    // Final send method
    public final String send() {

        if (!isValidRecipient()) {
            return "Failed: Invalid recipient for "
                    + getChannel();
        }

        String preview = message;

        if (preview.length() > 30) {
            preview = preview.substring(0, 30) + "...";
        }

        return "Channel: " + getChannel()
                + " | Recipient: " + recipient
                + " | Message: " + preview
                + " | Cost: GHS " + String.format("%.2f", getCost());
    }
}