package ms_exchange;

import java.time.Instant;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import ms_exchange.errorHandling.NoBreakEvenPointFoundCheckedException;

import main.EOffer;
import main.ProsumerOffer;
import main.Transaction;

public class DetermineTransactions {

	// private static Logger logger = LoggerFactory.getLogger(Auction.class);

	public static Set<Transaction> createTransactions(List<ProsumerOffer> bids, List<ProsumerOffer> asks)
			throws NoBreakEvenPointFoundCheckedException {

		Set<Transaction> transactions = new HashSet<>();
		int breakEvenPoint = determineBreakEvenPoint(bids, asks);
		// logger.info("BreakEvenPoint: " + breakEvenPoint);
		System.out.println("BreakEvenPoint: " + breakEvenPoint);
		if (breakEvenPoint < 0) {
			return null;
			// throw new NoBreakEvenPointFoundCheckedException("NoBreakEvenPointFound!");
		}

		float buyPrice = determineBuyPriceByAverageMechanism(bids, asks, breakEvenPoint);
		// logger.info("BuyPrice: " + buyPrice);
		System.out.println("BuyPrice: " + buyPrice);

		int transactionId = 0;
		for (int i = 0; i < breakEvenPoint + 1; ++i) {
			if (bids.get(i).getVolume() < asks.get(i).getVolume()) {
				Map<String, EOffer> prosumerIds = new HashMap<>();
				prosumerIds.put(bids.get(i).getProsumerId(), EOffer.Bid);
				prosumerIds.put(asks.get(i).getProsumerId(), EOffer.Ask);
				transactions.add(new Transaction(transactionId++, prosumerIds, Instant.now(), buyPrice,
						(float) bids.get(i).getVolume()));
			} else {
				Map<String, EOffer> prosumerIds = new HashMap<>();
				prosumerIds.put(bids.get(i).getProsumerId(), EOffer.Bid);
				prosumerIds.put(asks.get(i).getProsumerId(), EOffer.Ask);
				transactions.add(new Transaction(transactionId++, prosumerIds, Instant.now(), buyPrice,
						(float) asks.get(i).getVolume()));
			}
		}
		// logger.info("Transactions: " + transactions);
		System.out.println("Transactions: " + transactions);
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
			System.out.println("ListSize ist kleiner gleich 0!!");
			return -1;
		}

		for (int i = 0; i < listSize; ++i) {
			if (bids.get(i).getPricePerVolume() < asks.get(i).getPricePerVolume()) {
				return i - 1;
			}
		}
		if (bids.get(listSize - 1).getPricePerVolume() >= asks.get(listSize - 1).getPricePerVolume()) {
			return listSize - 1;
		}
		return breakEvenIndex;
	}

	private static float determineBuyPriceByAverageMechanism(List<ProsumerOffer> bids, List<ProsumerOffer> asks,
			int breakEvenIndex) {
		return (float) (bids.get(breakEvenIndex).getPricePerVolume() + asks.get(breakEvenIndex).getPricePerVolume()) / 2;
	}
}
