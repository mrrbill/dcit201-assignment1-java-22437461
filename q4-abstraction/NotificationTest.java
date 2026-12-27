// Name: Enoch Bill Berko
// Student ID: 22437461
// Question 4: Abstraction (Student Notification Service)
public class NotificationTest {
    public static void main(String[] args) {

        // Create notification service
        NotificationService service = new NotificationService();

        // 1. Valid SMS
        SmsNotification sms = new SmsNotification(
            "0241234567",
            "Your examination results are now available."
        );

        // 2. Valid Email
        EmailNotification email = new EmailNotification(
            "student@gmail.com",
            "Dear student, your registration has been confirmed."
        );

        // 3. Valid Push Notification
        PushNotification push = new PushNotification(
            "tok_123456789",
            "You have received a new notification from your faculty."
        );

        // 4. Invalid SMS
        SmsNotification invalidSms = new SmsNotification(
            "123456789",
            "This notification has an invalid phone number."
        );

        // 5. SMS longer than 160 characters
        SmsNotification longSms = new SmsNotification(
            "0559876543",
            "Dear student, this is an important announcement from the faculty. "
            + "Please remember that all students are required to complete "
            + "their course registration before the end of the semester. "
            + "Failure to do so may affect your examination eligibility."
        );

        // Add notifications to service
        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);
        service.add(longSms);

        // Send all notifications
        double totalCost = service.sendAll();

        // Display total cost
        System.out.println("\n===== TOTAL NOTIFICATION COST =====");

        System.out.printf("Total Cost: GHS %.2f%n", totalCost);

        // Schedule notifications
        service.scheduleAll("2027-01-05 08:00");
    }
}