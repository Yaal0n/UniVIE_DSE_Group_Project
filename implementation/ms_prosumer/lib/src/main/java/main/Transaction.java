package main;

import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public class Transaction {
	private int transactionId;
	private Map<String, EOffer> prosumerIds;
	private Instant timestamp;
	private double price;
	private double energy;
	
	
	@Override
	public String toString() {
		return "Transaction [transactionId=" + transactionId + ", prosumerIds=" + prosumerIds + ", timestamp="
				+ timestamp + ", price=" + price + ", energy=" + energy + "]";
	}


	@Override
	public int hashCode() {
		return Objects.hash(energy, price, prosumerIds, timestamp, transactionId);
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Transaction other = (Transaction) obj;
		return Double.doubleToLongBits(energy) == Double.doubleToLongBits(other.energy)
				&& Double.doubleToLongBits(price) == Double.doubleToLongBits(other.price)
				&& Objects.equals(prosumerIds, other.prosumerIds) && Objects.equals(timestamp, other.timestamp)
				&& transactionId == other.transactionId;
	}
	
	
}
