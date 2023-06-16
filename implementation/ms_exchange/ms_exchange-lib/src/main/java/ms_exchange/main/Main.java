package ms_exchange.main;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ms_exchange.logic.MsExchange;

public class Main {

	private static Logger logger = LoggerFactory.getLogger(Main.class);

	public static void main(String[] args) {
		// Setzen des Status auf "Instanz läuft"
		logger.info("-----------------------");
		System.out.println("&&&&&&&&&&&&&&&&");
		int port = 0;
		int portForSender = 0;
		if (args.length > 0) {
			port = Integer.parseInt(args[0]); // 5000-5100
			portForSender = Integer.parseInt(args[1]); // 9000-9100
			// port = 5000;
			// portForSender = 9000;
		}
		System.out.println("Port: " + port);
		System.out.println("PortForSender: " + portForSender);
		logger.info("Start Microservice...");
		MsExchange msExchangeInstance = new MsExchange(port, portForSender);
		msExchangeInstance.start();

	}
}
