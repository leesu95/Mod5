import java.util.ArrayList;

/**
 * WhatsAppTest
 * 
 * Purpose: A simple test script to prove WhatsAppService works with AlertSystem
 * without modifying AlertSystem or NotificationMedium.
 * 
 * @author Suzy Lee
 */
public class WhatsAppTest {
	/**
	 * Runs a quick test of WhatsAppService with AlertSystem.
	 * 
	 * @param args command line arguments (not used)
	 */
	public static void main(String[] args) {
		AlertSystem alertSystem = new AlertSystem();

		alertSystem.setMedium(new WhatsAppService());
		alertSystem.notifyUser("Hello from WhatsApp!");

		System.out.println("");
		ArrayList<String> log = alertSystem.getMessageLog();
		for (int i = 0; i < log.size(); i++) {
			System.out.println((i + 1) + ". " + log.get(i	));
		}
	}
}
