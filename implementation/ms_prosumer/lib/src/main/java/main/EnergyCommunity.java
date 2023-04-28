package main;

import java.util.List;

public class EnergyCommunity {
	private List<Prosumer> prosumers;
	
	public EnergyCommunity(List<Prosumer> prosumers) {
		this.prosumers = prosumers;
	}

	@Override
	public String toString() {
		StringBuilder sb = new StringBuilder();
		sb.append("EnergyCommunity:\n");
		for (Prosumer p : prosumers) {
			sb.append("   ");
	        sb.append(p.toString()).append("\n");
	    }
	    return sb.toString();
	}
	
	
}
