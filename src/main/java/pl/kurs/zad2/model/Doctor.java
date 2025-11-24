package pl.kurs.zad2.model;

import java.util.Objects;

public class Doctor {
    private String id;
    private String lastName;
    private String firstName;
    private String specialty;
    private String birthDate;
    private String nip;
    private String pesel;

    private Visit[] visits = new Visit[300];
    private int visitsCounter = 0;

    public Doctor(String id, String lastName, String firstName, String specialty, String birthDate, String nip, String pesel) {
        this.id = id;
        this.lastName = lastName;
        this.firstName = firstName;
        this.specialty = specialty;
        this.birthDate = birthDate;
        this.nip = nip;
        this.pesel = pesel;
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

    public String getSpecialty() {
        return specialty;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public String getNip() {
        return nip;
    }

    public String getPesel() {
        return pesel;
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
        Doctor doctor = (Doctor) o;
        return Objects.equals(id, doctor.id) && Objects.equals(lastName, doctor.lastName) && Objects.equals(firstName, doctor.firstName) && Objects.equals(specialty, doctor.specialty) && Objects.equals(birthDate, doctor.birthDate) && Objects.equals(nip, doctor.nip) && Objects.equals(pesel, doctor.pesel);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, lastName, firstName, specialty, birthDate, nip, pesel);
    }


}
