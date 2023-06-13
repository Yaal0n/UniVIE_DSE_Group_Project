package ms_exchange;

public class Main {

	public static void main(String[] args) {
		// Setzen des Status auf "Instanz läuft"
		System.out.println("-----------------------");
		int port = 0;
		int portForSender = 0;
		if (args.length > 0) {
//			port = Integer.parseInt(args[0]); // 5000-5100
//			portForSender = Integer.parseInt(args[1]); // 9000
			port = 5000;
			portForSender = 9000;
		}

		System.out.println("Port in Main: " + port);
		System.out.println("Start Microservice...");
		MsExchange msExchangeInstance = new MsExchange(port, portForSender);
		msExchangeInstance.start();

	}
}
