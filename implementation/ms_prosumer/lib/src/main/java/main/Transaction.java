package main;

import java.io.Serializable;
import java.time.Instant;
import java.util.Map;
import java.util.Objects;

public class Transaction implements Serializable {
	private static final long serialVersionUID = 1L;
	private int transactionId;
	private Map<String, EOffer> prosumerIds;
	private Instant timestamp;
	private float price;
	private float energy;
	
	public Transaction() {
		super();
	}

	public Transaction(int transactionId, Map<String, EOffer> prosumerIds, Instant timestamp, float price,
			float energy) {
		super();
		this.transactionId = transactionId;
		this.prosumerIds = prosumerIds;
		this.timestamp = timestamp;
		this.price = price;
		this.energy = energy;
	}
	
	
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
		return Float.floatToIntBits(energy) == Float.floatToIntBits(other.energy)
				&& Float.floatToIntBits(price) == Float.floatToIntBits(other.price)
				&& Objects.equals(prosumerIds, other.prosumerIds) && Objects.equals(timestamp, other.timestamp)
				&& transactionId == other.transactionId;
	}
}
