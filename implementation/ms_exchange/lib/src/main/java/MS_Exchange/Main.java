package ms_exchange;

public class Main {

	public static void main(String[] args) {
		// Setzen des Status auf "Instanz läuft"
		int port = 0;
		if (args.length > 0) {
			port = Integer.parseInt(args[0]);
		}
		System.out.println("Port in Main: " + port);
		MsExchange msExchangeInstance = new MsExchange(port);
		msExchangeInstance.start();

	}
}
