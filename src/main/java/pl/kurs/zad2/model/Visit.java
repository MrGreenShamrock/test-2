package pl.kurs.zad2.model;

import java.time.LocalDate;

public class Visit {
    private Doctor doctor;
    private Patient patient;
    private LocalDate visitDate;

    public Visit(Doctor doctor, Patient patient, LocalDate visitDate) {
        this.doctor = doctor;
        this.patient = patient;
        this.visitDate = visitDate;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public LocalDate getVisitDate() {
        return visitDate;
    }

    public int getYearFromDate() {
        return visitDate.getYear();
    }

}
