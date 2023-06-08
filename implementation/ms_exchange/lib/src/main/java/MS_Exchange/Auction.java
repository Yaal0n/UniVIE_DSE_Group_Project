package ms_exchange;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ms_exchange.errorHandling.EOfferTypeIsWrongCheckedException;
import ms_exchange.errorHandling.NoBreakEvenPointFoundCheckedException;

public class Auction {
	List<ProsumerOffer> bids = new ArrayList<>();
	List<ProsumerOffer> asks = new ArrayList<>();
	double pricePerkWh;
	boolean OfferDelivered = false;

	private static Logger logger = LoggerFactory.getLogger(Auction.class);

	public void storeNewBidOrAsk(ProsumerOffer offer) throws EOfferTypeIsWrongCheckedException {

		if (offer == null)
			throw new EOfferTypeIsWrongCheckedException("EOfferTypeIsWrong!");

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

	public List<ProsumerOffer> getBids() {
		return bids;
	}

	public void setBids(List<ProsumerOffer> bids) {
		this.bids = bids;
	}

	public List<ProsumerOffer> getAsks() {
		return asks;
	}

	public void setAsks(List<ProsumerOffer> asks) {
		this.asks = asks;
	}

	public List<Transaction> close() throws NoBreakEvenPointFoundCheckedException {
		bids.sort(Comparator.comparing(ProsumerOffer::getPricePerVolume).reversed());
		asks.sort(Comparator.comparing(ProsumerOffer::getPricePerVolume));
		return DetermineTransactions.createTransactions(bids, asks);
	}

	public List<Transaction> closeTest(List<ProsumerOffer> asksTest, List<ProsumerOffer> bidsTest)
			throws NoBreakEvenPointFoundCheckedException {
		bidsTest.sort(Comparator.comparing(ProsumerOffer::getPricePerVolume).reversed());
		asksTest.sort(Comparator.comparing(ProsumerOffer::getPricePerVolume));
		logger.info("bids: " + bidsTest);
		logger.info("asks: " + asksTest);
		return DetermineTransactions.createTransactions(bidsTest, asksTest);
	}

	private Transaction createTransaction() {
		return new Transaction();
	}
}
