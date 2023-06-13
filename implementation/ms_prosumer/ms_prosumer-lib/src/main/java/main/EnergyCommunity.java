package main;

import java.util.List;

// UNUSED CLASS
public class EnergyCommunity {
	public static List<Prosumer> prosumers;
	
	public static Prosumer findProsumerById(String id) {
        for (Prosumer prosumer : prosumers) {
            if (prosumer.getId().equals(id)) {
                return prosumer;
            }
        }
        
        throw new IllegalArgumentException("No Prosumer found with ID: " + id);
    }
}
