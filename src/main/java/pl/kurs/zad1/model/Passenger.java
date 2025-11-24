package pl.kurs.zad1.model;

public class Passenger {
    private final String name;
    private final String surname;
    private final double weight;

    public Passenger(String name, String surname, double weight) {
        this.name = name;
        this.surname = surname;
        this.weight = weight;
    }

    public Passenger(Passenger passengerForClone) {
        this.name = passengerForClone.name;
        this.surname = passengerForClone.surname;
        this.weight = passengerForClone.weight;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public double getWeight() {
        return weight;
    }

    @Override
    public String toString() {
        return "Passenger{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", weight=" + weight +
                '}';
    }
}
