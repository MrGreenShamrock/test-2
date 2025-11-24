package pl.kurs.zad2.app;

import pl.kurs.zad2.model.Doctor;
import pl.kurs.zad2.model.Patient;
import pl.kurs.zad2.model.Visit;
import pl.kurs.zad2.service.MedicalDataAnalyzer;
import pl.kurs.zad2.service.MedicalDataLoader;

public class Runner {

    public static void main(String[] args) throws Exception {

        Doctor[] doctorList = MedicalDataLoader.loadDoctors("src/main/resources/lekarze.txt");
        Patient[] patientList = MedicalDataLoader.loadPatients("src/main/resources/pacjenci.txt");
        Visit[] visitList = MedicalDataLoader.loadVisits("src/main/resources/wizyty.txt");

        Doctor doctorWithMostVisits = MedicalDataAnalyzer.findDoctorWithMostVisits(doctorList, doctorList.length);
        System.out.println("Lekarz z największą liczbą wizyt : " + doctorWithMostVisits.getLastName() + " "
                + doctorWithMostVisits.getFirstName() + ". Liczba wizyt: " + doctorWithMostVisits.getVisits().length);

        Patient patientWithMostVisits = MedicalDataAnalyzer.findPatientWithMostVisits(patientList, patientList.length);
        System.out.println("Pacjent z największą liczbą wizyt: " + patientWithMostVisits.getLastName() + " "
                + patientWithMostVisits.getFirstName() + ". Liczba wizyt: " + patientWithMostVisits.getVisits().length);

        String yearWithMostVisitsForPatient = MedicalDataAnalyzer.findYearWithMostVisitsForPatient(visitList, visitList.length);
        System.out.println("Rok z największą liczbą wizyt: " + yearWithMostVisitsForPatient);

        Doctor[] top5OldestDoctors = MedicalDataAnalyzer.getTop5OldestDoctors(doctorList, doctorList.length);

        System.out.println("======= TOP 5 - Najstarsi lekarze ==========");
        for (Doctor d : top5OldestDoctors) {
            System.out.println(d.getFirstName() + " " + d.getLastName() + ". Data urodzenia: " + d.getBirthDate());
        }

        Doctor[] top5DoctorsWithMostVisits = MedicalDataAnalyzer.getTop5DoctorsWithMostVisits(doctorList, doctorList.length);
        System.out.println("======= TOP 5 - lekarze z najwięszką liczbą wizyt ==========");
        for (Doctor d : top5DoctorsWithMostVisits) {
            System.out.println(d.getFirstName() + " " + d.getLastName() + ". Liczba wizyt: " + d.getVisits().length);
        }

        String specializationWithMostVisits = MedicalDataAnalyzer.findSpecializationWithMostVisits(doctorList, doctorList.length);
        System.out.println("Specjalizacja z największą liczbą wizyt: " + specializationWithMostVisits);

        Patient[] patientsWithMin5Doctors = MedicalDataAnalyzer.findPatientsWithMin5Doctors(patientList, patientList.length);
        if (patientsWithMin5Doctors != null && patientsWithMin5Doctors.length > 0) {
            System.out.println("Pacjenci ktorzy byli u minumum 5ciu roznych lekarzy: ");
            for (Patient p : patientsWithMin5Doctors) {
                System.out.println(p.getFirstName() + " " + p.getLastName());
            }
        } else {
            System.out.println("Brak pacjentów ktorzy byli u minumum 5ciu roznych lekarzy.");
        }

        Doctor[] doctorsWithOnePatient = MedicalDataAnalyzer.findDoctorsWithOnePatient(doctorList, doctorList.length);
        if (doctorsWithOnePatient != null && doctorsWithOnePatient.length > 0) {
            System.out.println("Lekarze ktorzy przyjeli tylko jednego pacjenta: ");
            for (Doctor d : doctorsWithOnePatient) {
                System.out.println(d.getFirstName() + " " + d.getLastName());
            }
        } else {
            System.out.println("Brak lekarzy ktorzy przyjeli tylko jednego pacjenta.");
        }
    }
}
