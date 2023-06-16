package ms_exchange.logic;

import java.time.Instant;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import messageData.EOffer;
import messageData.ProsumerOffer;
import messageData.Transaction;
import ms_exchange.errorHandling.TransactionWithoutBidAndAskUncheckedException;

public class DetermineTransactions {

	private static Logger logger = LoggerFactory.getLogger(DetermineTransactions.class);

	public static Set<Transaction> createTransactions(List<ProsumerOffer> bids, List<ProsumerOffer> asks) {

		Set<Transaction> transactions = new HashSet<>();
		int breakEvenPoint = determineBreakEvenPoint(bids, asks);
		logger.info("BreakEvenPoint: " + breakEvenPoint);
		if (breakEvenPoint < 0) {
			logger.warn("BreakEvenPoint is less then 0 - so no Transactions will be created");
			return null;
		}

		float buyPrice = determineBuyPriceByAverageMechanism(bids, asks, breakEvenPoint);
		logger.info("BuyPrice: " + buyPrice);
		Random random = new Random();
		for (int i = 0; i < breakEvenPoint + 1; ++i) {
			if (bids.get(i).getVolume() < asks.get(i).getVolume()) {
				Map<String, EOffer> prosumerIds = new HashMap<>();
				prosumerIds.put(bids.get(i).getProsumerId(), EOffer.Bid);
				prosumerIds.put(asks.get(i).getProsumerId(), EOffer.Ask);
				transactions.add(new Transaction(Math.abs(random.nextLong()), prosumerIds, Instant.now(), buyPrice,
						bids.get(i).getVolume()));
			} else {
				Map<String, EOffer> prosumerIds = new HashMap<>();
				prosumerIds.put(bids.get(i).getProsumerId(), EOffer.Bid);
				prosumerIds.put(asks.get(i).getProsumerId(), EOffer.Ask);
				transactions.add(new Transaction(Math.abs(random.nextLong()), prosumerIds, Instant.now(), buyPrice,
						asks.get(i).getVolume()));
			}
		}

		for (Transaction transaction : transactions) {
			if (transaction.getProsumerOffers().containsValue(EOffer.Bid)
					&& transaction.getProsumerOffers().containsValue(EOffer.Ask)) {

			} else {
				transactions.remove(transaction);
				throw new TransactionWithoutBidAndAskUncheckedException("Transaction is not valid!");
			}
		}
		logger.info("Transactions created: " + transactions);
		return transactions;
	}

	private static int determineBreakEvenPoint(List<ProsumerOffer> bids, List<ProsumerOffer> asks) {
		int breakEvenIndex = -1;
		int listSize = 0;
		if (bids.size() >= asks.size()) {
			listSize = asks.size();
		} else {
			listSize = bids.size();
		}

		if (listSize <= 0) {
			return -1;
		}

		if (bids.get(listSize - 1).getPricePerVolume() >= asks.get(listSize - 1).getPricePerVolume()) {
			return listSize - 1;
		}

		for (int i = 0; i < listSize; ++i) {
			if (bids.get(i).getPricePerVolume() < asks.get(i).getPricePerVolume()) {
				return i - 1;
			}
		}

		return breakEvenIndex;
	}

	private static float determineBuyPriceByAverageMechanism(List<ProsumerOffer> bids, List<ProsumerOffer> asks,
			int breakEvenIndex) {
		return (bids.get(breakEvenIndex).getPricePerVolume() + asks.get(breakEvenIndex).getPricePerVolume()) / 2;
	}
}
