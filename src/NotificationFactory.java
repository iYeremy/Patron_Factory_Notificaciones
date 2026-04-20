package notifications;

public class NotificationFactory{

	public Notification createNotification(String type){
		Notification notification = null;

		if (type.equals("mail")){
			notification = new NotificationMail();
		} else if (type.equals("SMS")){
			notification = new NotificationSMS();
		} else if (type.equals("whatsapp")){
			notification = new NotificationWhatsapp();
		}

		return notification;
	}

}
