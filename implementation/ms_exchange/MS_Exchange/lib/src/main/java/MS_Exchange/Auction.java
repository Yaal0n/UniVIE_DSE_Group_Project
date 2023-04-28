package MS_Exchange;

import java.util.PriorityQueue;
import java.util.Queue;

public class Auction {
	Queue<ProsumerOffer> bids = new PriorityQueue<>();
	Queue<ProsumerOffer> asks = new PriorityQueue<>();
	double pricePerkWh;

	public Queue<ProsumerOffer> getBids() {
		return bids;
	}

	public void setBids(Queue<ProsumerOffer> bids) {
		this.bids = bids;
	}

	public Queue<ProsumerOffer> getAsks() {
		return asks;
	}

	public void setAsks(Queue<ProsumerOffer> asks) {
		this.asks = asks;
	}

	public void close() {

	}

	public Transaction auctionResult() {
		return new Transaction();
	}
}
