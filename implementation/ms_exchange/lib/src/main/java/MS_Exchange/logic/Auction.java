package ms_exchange.logic;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import main.EOffer;
import main.ProsumerOffer;
import main.Transaction;
import ms_exchange.errorHandling.EOfferTypeIsWrongCheckedException;

public class Auction {
	private List<ProsumerOffer> bids = new ArrayList<>();
	private List<ProsumerOffer> asks = new ArrayList<>();
	private boolean OfferDelivered = false;

	private static Logger logger = LoggerFactory.getLogger(Auction.class);

	public Auction() {
		super();
	}

	public void storeNewBidOrAsk(ProsumerOffer offer) throws EOfferTypeIsWrongCheckedException {

		if (offer == null) {
			throw new EOfferTypeIsWrongCheckedException("EOfferTypeIsWrong!");
		}
		if (offer.offerType == EOffer.Bid) {
			bids.add(offer);
			CheckProsumerBidsAndAsks.setBids();
		} else if (offer.offerType == EOffer.Ask) {
			asks.add(offer);
			CheckProsumerBidsAndAsks.setAsks();
		} else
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

	public boolean isAuctionFull() {
		if (bids.size() >= 10 || asks.size() >= 10)
			return true;
		return false;
	}

	public boolean isAuctionEmpty() {
		if (bids.size() <= 0 && asks.size() <= 0)
			return true;
		return false;
	}

	public Set<Transaction> close() {
		bids.sort(Comparator.comparing(ProsumerOffer::getPricePerVolume).reversed());
		asks.sort(Comparator.comparing(ProsumerOffer::getPricePerVolume));
		CheckProsumerBidsAndAsks.clearBidsAndAsks();

		logger.info("bids when close() is triggerred: " + bids);
		logger.info("asks when close() is triggerred: " + asks);
		return DetermineTransactions.createTransactions(bids, asks);
	}
}
