package MS_Exchange;

import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;

public class Auction {
	Queue<ProsumerBid> bids = new PriorityQueue<>();
	Queue<ProsumerAsk> asks = new PriorityQueue<>();
	NetworkHandler network = new NetworkHandler();

	public Auction(Queue<ProsumerBid> bids, NetworkHandler network) {
		super();
		this.bids = bids;
		this.network = network;
	}

	public void close() {

	}

	private List<Transaction> determineSucesfullTransactions() {

	}
}
