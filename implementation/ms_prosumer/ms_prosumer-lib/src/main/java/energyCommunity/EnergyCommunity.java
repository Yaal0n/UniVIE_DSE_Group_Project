package energyCommunity;

import java.util.List;

import prosumer.Prosumer;

// UNUSED CLASS
public class EnergyCommunity {
	public static List<Prosumer> prosumers;
	
	public static Prosumer findProsumerById(String id) {
        for (Prosumer prosumer : prosumers) {
            if (prosumer.getId().equals(id)) {
                return prosumer;
            }
        }
        
        return null;
    }
	
	public static float calculateAverageEnergy() {
        float totalEnergy = 0;
        for (Prosumer prosumer : prosumers) {
            totalEnergy += prosumer.getEnergyAvailable();
        }
        return totalEnergy / prosumers.size();
    }
}
