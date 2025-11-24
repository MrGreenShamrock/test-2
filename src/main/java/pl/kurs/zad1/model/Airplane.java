package pl.kurs.zad1.model;

public class Airplane {
    private final String name;
    private final double capacityInKilos;
    private final int standardSeats;
    private final int premiumSeats;

    public Airplane(String name, double capacityInKilos, int standardSeats, int premiumSeats) {
        this.name = name;
        this.capacityInKilos = capacityInKilos;
        this.standardSeats = standardSeats;
        this.premiumSeats = premiumSeats;
    }

    public String getName() {
        return name;
    }

    public double getCapacityInKilos() {
        return capacityInKilos;
    }

    public int getStandardSeats() {
        return standardSeats;
    }

    public int getPremiumSeats() {
        return premiumSeats;
    }

    @Override
    public String toString() {
        return "Airplane{" +
                "name='" + name + '\'' +
                ", capacityInKilos=" + capacityInKilos +
                ", standardSeats=" + standardSeats +
                ", premiumSeats=" + premiumSeats +
                '}';
    }
}
