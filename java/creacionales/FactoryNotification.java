
interface Notification {
    void send(String message);
}

class EmailNotification implements Notification {

    public void send(String message) {
        System.out.println("Enviando Email: " + message);
    }
}

class SMSNotification implements Notification {

    public void send(String message) {
        System.out.println("Enviando SMS: " + message);
    }
}

class NotificationFactory {

    public static Notification createNotification(String type) {

        if (type.equalsIgnoreCase("email")) {
            return new EmailNotification();
        }

        else if (type.equalsIgnoreCase("sms")) {
            return new SMSNotification();
        }

        else {
            throw new IllegalArgumentException("Tipo de notificación desconocido");
        }
    }
}

public class FactoryNotification {

    public static void main(String[] args) {

        Notification notification =
                NotificationFactory.createNotification("email");

        notification.send(
                "Aldair, debe 1000$ a Fortnite por no pagar el club, porfavor comuniquese con nosotros."
        );
    }
}