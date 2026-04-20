
package notifications;

public class Main{
	public static void main(String[] args) {

		NotificationFactory factory = new NotificationFactory();

		Subject pepe = new Subject(factory);

		pepe.sendNotificacion("SMS");

	}
}
