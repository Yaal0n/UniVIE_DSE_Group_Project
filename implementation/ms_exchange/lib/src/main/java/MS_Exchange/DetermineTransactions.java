package ms_exchange;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import ms_exchange.errorHandling.NoBreakEvenPointFoundCheckedException;

public class DetermineTransactions {
	public static List<Transaction> createTransactions(List<ProsumerOffer> bids, List<ProsumerOffer> asks)
			throws NoBreakEvenPointFoundCheckedException {

		List<Transaction> transactions = new ArrayList();
		int breakEvenPoint = determineBreakEvenPoint(bids, asks);
		if (breakEvenPoint < 0) {
			throw new NoBreakEvenPointFoundCheckedException("NoBreakEvenPointFound!");
		}

		double buyPrice = determineBuyPriceByAverageMechanism(bids, asks, breakEvenPoint);

		int transactionId = 0;
		for (int i = 0; i < breakEvenPoint; ++i) {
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
		return transactions;
	}

	private static int determineBreakEvenPoint(List<ProsumerOffer> bids, List<ProsumerOffer> asks) {
		int breakEvenIndex = -1;
		for (int i = 0; i < bids.size(); ++i) {
			for (int j = 0; j < asks.size(); ++j) {
				if (bids.get(i).getPricePerVolume() < asks.get(i).getPricePerVolume()) {
					return i - 1;
				}
			}
		}
		return breakEvenIndex;
	}

	private static double determineBuyPriceByAverageMechanism(List<ProsumerOffer> bids, List<ProsumerOffer> asks,
			int breakEvenIndex) {
		return (bids.get(breakEvenIndex).getPricePerVolume() + asks.get(breakEvenIndex).getPricePerVolume()) / 2;
	}
}
