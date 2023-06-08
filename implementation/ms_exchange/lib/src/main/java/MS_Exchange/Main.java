package ms_exchange;

public class Main {

	public static void main(String[] args) {
		// Setzen des Status auf "Instanz läuft"

		MsExchange msExchangeInstance = new MsExchange();
		msExchangeInstance.start();

	}
}
