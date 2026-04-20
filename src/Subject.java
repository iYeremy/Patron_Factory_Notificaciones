
package notifications;

import notifications.NotificationFactory;

public class Subject{
	NotificationFactory factory;

	public Subject(NotificationFactory factory){
		this.factory = factory;
	}

	public void sendNotificacion(String type){
		Notification notification;
		
		notification = factory.createNotification(type);

		notification.display();
	}
}
