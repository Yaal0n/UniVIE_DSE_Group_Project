package ms_exchange;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import ms_exchange.errorHandling.NoBreakEvenPointFoundCheckedException;

public class DetermineTransactions {

	// private static Logger logger = LoggerFactory.getLogger(Auction.class);

	public static List<Transaction> createTransactions(List<ProsumerOffer> bids, List<ProsumerOffer> asks)
			throws NoBreakEvenPointFoundCheckedException {

		List<Transaction> transactions = new ArrayList();
		int breakEvenPoint = determineBreakEvenPoint(bids, asks);
		// logger.info("BreakEvenPoint: " + breakEvenPoint);
		System.out.println("BreakEvenPoint: " + breakEvenPoint);
		if (breakEvenPoint < 0) {
			throw new NoBreakEvenPointFoundCheckedException("NoBreakEvenPointFound!");
		}

		double buyPrice = determineBuyPriceByAverageMechanism(bids, asks, breakEvenPoint);
		// logger.info("BuyPrice: " + buyPrice);
		System.out.println("BuyPrice: " + buyPrice);

		int transactionId = 0;
		for (int i = 0; i < breakEvenPoint + 1; ++i) {
			if (bids.get(i).getVolume() < asks.get(i).getVolume()) {
				List<String> prosumerIds = new ArrayList();
				prosumerIds.addAll(Arrays.asList(bids.get(i).getProsumerId(), asks.get(i).getProsumerId()));
				transactions.add(new Transaction(transactionId++, prosumerIds, Instant.now(), buyPrice,
						bids.get(i).getVolume()));
			} else {
				List<String> prosumerIds = new ArrayList();
				prosumerIds.addAll(Arrays.asList(bids.get(i).getProsumerId(), asks.get(i).getProsumerId()));
				transactions.add(new Transaction(transactionId++, prosumerIds, Instant.now(), buyPrice,
						asks.get(i).getVolume()));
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

	private static double determineBuyPriceByAverageMechanism(List<ProsumerOffer> bids, List<ProsumerOffer> asks,
			int breakEvenIndex) {
		return (bids.get(breakEvenIndex).getPricePerVolume() + asks.get(breakEvenIndex).getPricePerVolume()) / 2;
	}
}
