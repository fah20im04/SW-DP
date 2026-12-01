// Factory Design Pattern example
interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Sending email: " + message);
    }
}

class SMSNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("Sending SMS: " + message);
    }
}

class NotificationFactory {
    // The factory decides which concrete notification to create.
    public static Notification createNotification(String type) {
        if ("email".equalsIgnoreCase(type)) {
            return new EmailNotification();
        }
        if ("sms".equalsIgnoreCase(type)) {
            return new SMSNotification();
        }
        throw new IllegalArgumentException(
                "Unknown notification type: " + type + ". Use email or sms.");
    }
}

public class Main {
   public static void main(String[] args) {

    // Create Email notification
    String emailType = "email";
    Notification emailNotification =
            NotificationFactory.createNotification(emailType);

    emailNotification.send("Hello from Email notification!");


    // Create SMS notification
    String smsType = "sms";
    Notification smsNotification =
            NotificationFactory.createNotification(smsType);

    smsNotification.send("Hello from SMS notification!");
}
}
