package MS_Exchange;

public class ProsumerBid {
	int bidPrice;
	static int bidCounter = 0;
	int bidVolume;
	int id;

	public ProsumerBid(int bidPrice, int bidVolume, int id) {
		super();
		this.bidPrice = bidPrice;
		this.bidVolume = bidVolume;
		this.id = id;
	}

}
