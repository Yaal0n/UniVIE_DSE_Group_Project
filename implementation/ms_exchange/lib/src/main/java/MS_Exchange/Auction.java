package ms_exchange;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

import ms_exchange.errorHandling.EOfferTypeIsWrongCheckedException;

public class Auction {
	Queue<ProsumerOffer> bids = new PriorityQueue<>(Comparator.comparing(ProsumerOffer::getPricePerVolume).reversed());
	Queue<ProsumerOffer> asks = new PriorityQueue<>(Comparator.comparing(ProsumerOffer::getPricePerVolume));
	double pricePerkWh;
	boolean OfferDelivered = false;

	public void storeNewBidOrAsk(ProsumerOffer offer) throws EOfferTypeIsWrongCheckedException {
		if (offer.offerType == EOffer.Bid)
			bids.add(offer);
		else if (offer.offerType == EOffer.Ask)
			asks.add(offer);
		else
			throw new EOfferTypeIsWrongCheckedException("EOfferTypeIsWrong!");
	}

	public boolean isOfferDelivered() {
		return OfferDelivered;
	}

	public void setOfferDelivered(boolean offerDelivered) {
		OfferDelivered = offerDelivered;
	}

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

	private Transaction createTransaction() {
		return new Transaction();
	}
}
