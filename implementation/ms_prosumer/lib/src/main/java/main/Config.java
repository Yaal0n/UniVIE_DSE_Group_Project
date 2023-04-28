package main;

import java.util.List;

public class Config {
    private List<ProsumerConfig> prosumers;

    public List<ProsumerConfig> getProsumers() {
        return prosumers;
    }

    public void setProsumers(List<ProsumerConfig> prosumers) {
        this.prosumers = prosumers;
    }

    public static class ProsumerConfig {
        private String id;
        private float energy_available;
        private float initial_balance;
        private List<ProducerConfig> producers;
        private List<ConsumerConfig> consumers;

        // Getters and setters for ProsumerConfig attributes
        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public float getEnergy_available() {
            return energy_available;
        }

        public void setEnergy_available(float energy_available) {
            this.energy_available = energy_available;
        }

        public float getInitial_balance() {
            return initial_balance;
        }

        public void setInitial_balance(float initial_balance) {
            this.initial_balance = initial_balance;
        }

        public List<ProducerConfig> getProducers() {
            return producers;
        }

        public void setProducers(List<ProducerConfig> producers) {
            this.producers = producers;
        }

        public List<ConsumerConfig> getConsumers() {
            return consumers;
        }

        public void setConsumers(List<ConsumerConfig> consumers) {
            this.consumers = consumers;
        }
    }

    public static class ProducerConfig {
        private String id;
        private float power_rating;
        private float producing_hours;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public float getPower_rating() {
            return power_rating;
        }

        public void setPower_rating(float power_rating) {
            this.power_rating = power_rating;
        }

        public float getProducing_hours() {
            return producing_hours;
        }

        public void setProducing_hours(float producing_hours) {
            this.producing_hours = producing_hours;
        }
    }

    public static class ConsumerConfig {
        private String id;
        private float power_rating;
        private float consuming_hours;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public float getPower_rating() {
            return power_rating;
        }

        public void setPower_rating(float power_rating) {
            this.power_rating = power_rating;
        }

        public float getConsuming_hours() {
            return consuming_hours;
        }

        public void setConsuming_hours(float consuming_hours) {
            this.consuming_hours = consuming_hours;
        }
    }
}
