package pl.kurs.zad2.model;

import java.util.Objects;

public class Patient {
    private String id;
    private String lastName;
    private String firstName;
    private String pesel;
    private String birthDate;

    private Visit[] visits = new Visit[300];
    private int visitsCounter = 0;

    public Patient(String id, String lastName, String firstName, String pesel, String birthDate) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.pesel = pesel;
        this.birthDate = birthDate;
    }

    public String getId() {
        return id;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getPesel() {
        return pesel;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void addVisit(Visit visit) {
        if (visitsCounter < visits.length) {
            visits[visitsCounter++] = visit;
        }
    }

    public Visit[] getVisits() {
        Visit[] result = new Visit[visitsCounter];
        for (int i = 0; i < visitsCounter; i++) {
            result[i] = visits[i];
        }
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Patient patient = (Patient) o;
        return Objects.equals(id, patient.id) && Objects.equals(lastName, patient.lastName) && Objects.equals(firstName, patient.firstName) && Objects.equals(pesel, patient.pesel) && Objects.equals(birthDate, patient.birthDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, lastName, firstName, pesel, birthDate);
    }
}
