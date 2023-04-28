package main;

import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;

import java.io.InputStream;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        EnergyCommunity community = readSettings();
        System.out.println(community);
    }
    
    public static EnergyCommunity readSettings() {
    	Yaml yaml = new Yaml(new Constructor(Config.class));
        InputStream inputStream = Main.class.getClassLoader().getResourceAsStream("config.yaml");
        Config config = yaml.load(inputStream);

        List<Prosumer> prosumers = config.getProsumers().stream()
                .map(p -> {
                    List<Producer> producers = p.getProducers().stream()
                            .map(pr -> new Producer(p.getId(), pr.getId(), pr.getPower_rating(), pr.getProducing_hours()))
                            .collect(Collectors.toList());
                    List<Consumer> consumers = p.getConsumers().stream()
                            .map(c -> new Consumer(p.getId(), c.getId(), c.getPower_rating(), c.getConsuming_hours()))
                            .collect(Collectors.toList());
                    return new Prosumer(p.getId(), p.getEnergy_available(), p.getInitial_balance(), producers, consumers);
                })
                .collect(Collectors.toList());
        
        return new EnergyCommunity(prosumers);

    }
}
