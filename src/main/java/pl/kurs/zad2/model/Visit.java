package pl.kurs.zad2.model;

public class Visit {
    private Doctor doctor;
    private Patient patient;
    private String visitDate;

    public Visit(Doctor doctor, Patient patient, String visitDate) {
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

    public String getVisitDate() {
        return visitDate;
    }

    public String getYearFromDate(String date) {
        if (date == null || date.length() < 4) {
            return null;
        }
        return date.substring(0, 4);
    }

}
