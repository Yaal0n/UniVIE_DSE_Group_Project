package ms_exchange;

import java.util.PriorityQueue;
import java.util.Queue;

import ms_exchange.errorHandling.EOfferTypeIsWrong;

public class Auction {
	Queue<ProsumerOffer> bids = new PriorityQueue<>();
	Queue<ProsumerOffer> asks = new PriorityQueue<>();
	double pricePerkWh;
	boolean OfferDelivered = false;

	public void storeNewBidOrAsk(ProsumerOffer offer) throws EOfferTypeIsWrong {
		if (offer.offerType == EOffer.Bid)
			bids.add(offer);
		else if (offer.offerType == EOffer.Ask)
			asks.add(offer);
		else
			throw new EOfferTypeIsWrong("EOfferTypeIsWrong!");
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

	public Transaction auctionResult() {
		return new Transaction();
	}
}
