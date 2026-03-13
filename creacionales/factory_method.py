from abc import ABC, abstractmethod


class Notification(ABC):

    @abstractmethod
    def send(self, message):
        pass


class EmailNotification(Notification):

    def send(self, message):
        print(f"Enviando Email: {message}")


class SMSNotification(Notification):

    def send(self, message):
        print(f"Enviando SMS: {message}")


class NotificationFactory:

    @staticmethod
    def create_notification(type_notification):

        if type_notification == "email":
            return EmailNotification()

        elif type_notification == "sms":
            return SMSNotification()

        else:
            raise ValueError("Tipo de notificación desconocido")


notification = NotificationFactory.create_notification("email")
notification.send("Hola Aldair, debe 1000$ al banco de Pichincha, porfavor comuniquese con nosotros.")


