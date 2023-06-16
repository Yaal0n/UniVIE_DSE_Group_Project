package messageData;

import java.io.Serializable;
import java.time.Instant;
import java.util.Map;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;


public class Transaction implements Serializable {
	private static final long serialVersionUID = 1L;
	private long transactionId;
	private Map<String, EOffer> prosumerOffers;
	private Instant timestamp;
	private float price;
	private float energy;
	
	public Transaction() {
		super();
	}
	
	@JsonCreator
    public Transaction(@JsonProperty("transactionId") long transactionId,
                    @JsonProperty("prosumerOffers") Map<String, EOffer> prosumerOffers,
                    @JsonProperty("timestamp") Instant timestamp,
                    @JsonProperty("price") float price,
    				@JsonProperty("energy") float energy){
		this.transactionId = transactionId;
		this.prosumerOffers = prosumerOffers;
		this.timestamp = timestamp;
		this.price = price;
		this.energy = energy;
    }

	
	public long getTransactionId() {
		return this.transactionId;
	}
	
	public Instant getTimestamp() {
		return this.timestamp;
	}
	
	public void setTransactionId(long id) {
		this.transactionId = id;
	}
	
	public Map<String, EOffer> getProsumerOffers() {
		return this.prosumerOffers;
	}
	
	public float getPrice() {
		return this.price;
	}
	
	public float getEnergy() {
		return this.energy;
	}
	
	
	@Override
	public String toString() {
		return "Transaction [transactionId=" + transactionId + ", prosumerOffers=" + prosumerOffers + ", timestamp="
				+ timestamp + ", price=" + price + ", energy=" + energy + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(transactionId);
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
		return transactionId == other.transactionId;
	}

	
}
