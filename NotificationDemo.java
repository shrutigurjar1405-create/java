interface Notifier {
    void sendNotification();
}
class EmailNotifier implements Notifier {
    public void sendNotification() {
        System.out.println("Email Notification: You got a new email!");
    }
}
class SMSNotifier implements Notifier {
    public void sendNotification() {
        System.out.println("SMS Notification: You got a new message!");
    }
}
class PushNotifier implements Notifier {
    public void sendNotification() {
        System.out.println("Push Notification: New alert from app!");
    }
}

public class NotificationDemo {
    public static void main(String args[]) {
        Notifier email = new EmailNotifier();
        Notifier sms = new SMSNotifier();
        Notifier push = new PushNotifier();
        
        email.sendNotification();
        sms.sendNotification();
        push.sendNotification();
    }
}

