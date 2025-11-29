package pl.kurs.zad2.service;

import pl.kurs.zad2.model.Doctor;
import pl.kurs.zad2.model.Patient;
import pl.kurs.zad2.model.Visit;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class MedicalDataLoader {
    static Doctor[] doctors = new Doctor[300];
    static int doctorsCounter = 0;
    static String[] usedNips = new String[300];
    static int usedNipsCounter = 0;
    static Patient[] patients = new Patient[300];
    static int patientCounter = 0;
    static Visit[] visits = new Visit[300];
    static int visitCounter = 0;

    public static Doctor[] loadDoctors(String filename) throws IOException {
        try (

                BufferedReader bufferedReader = new BufferedReader(new FileReader(filename))

        ) {
            String line = bufferedReader.readLine();
            while ((line = bufferedReader.readLine()) != null && doctorsCounter < doctors.length) {
                String[] parts = line.trim().split("\t");
                if (parts.length != 7) {
                    continue;
                }
                boolean nipExists = false;
                String nip = parts[5];
                for (int i = 0; i < usedNipsCounter; i++) {
                    if (usedNips[i].equals(nip)) {
                        nipExists = true;
                        break;
                    }
                }
                if (nipExists) {
                    continue;
                }
                usedNips[usedNipsCounter++] = nip;

                doctors[doctorsCounter++] = new Doctor(
                        parts[0], parts[1], parts[2], parts[3], parts[4], parts[5], parts[6]);
            }
        }
        return copyDoctors(doctors, doctorsCounter);
    }

    public static Patient[] loadPatients(String filename) throws IOException {

        try (

                BufferedReader bufferedReader = new BufferedReader(new FileReader(filename))

        ) {
            String line;
            while ((line = bufferedReader.readLine()) != null && patientCounter < patients.length) {
                String[] parts = line.trim().split("\t");
                if (parts.length != 5) {
                    continue;
                }
                patients[patientCounter++] = new Patient(
                        parts[0], parts[1], parts[2], parts[3], parts[4]);
            }
        }
        return copyPatients(patients, patientCounter);
    }

    public static Doctor findDoctorById(String id) {
        for (int i = 0; i < doctorsCounter; i++) {
            if (doctors[i].getId().equals(id)) {
                return doctors[i];
            }
        }
        return null;
    }

    public static Patient findPatientById(String id) {
        for (int i = 0; i < patientCounter; i++) {
            if (patients[i].getId().equals(id)) {
                return patients[i];
            }
        }
        return null;
    }

    public static Visit[] loadVisits(String filename) throws IOException {
        try (

                BufferedReader bufferedReader = new BufferedReader(new FileReader(filename))

        ) {
            String line = bufferedReader.readLine();
            while ((line = bufferedReader.readLine()) != null && visitCounter < visits.length) {

                String[] parts = line.trim().split("\t");
                if (parts.length != 3) {
                    continue;
                }
                String doctorId = parts[0].trim();
                String patientId = parts[1].trim();

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-M-d");
                LocalDate visitDate = LocalDate.parse(parts[2].trim(), formatter);

                Doctor doctor = findDoctorById(doctorId);
                Patient patient = findPatientById(patientId);

                if (doctor != null && patient != null) {
                    Visit visit = new Visit(doctor, patient, visitDate);
                    visits[visitCounter++] = visit;

                    doctor.addVisit(visit);
                    patient.addVisit(visit);
                }
            }
        }
        return copyVisits(visits, visitCounter);
    }

    private static Patient[] copyPatients(Patient[] patients, int size) {
        Patient[] copyOfPatients = new Patient[size];
        for (int i = 0; i < size; i++) {
            copyOfPatients[i] = patients[i];
        }
        return copyOfPatients;
    }

    private static Doctor[] copyDoctors(Doctor[] doctors, int size) {
        Doctor[] copyOfDoctors = new Doctor[size];
        for (int i = 0; i < size; i++) {
            copyOfDoctors[i] = doctors[i];
        }
        return copyOfDoctors;
    }

    private static Visit[] copyVisits(Visit[] visits, int size) {
        Visit[] copyOfVisits = new Visit[size];
        for (int i = 0; i < size; i++) {
            copyOfVisits[i] = visits[i];
        }
        return copyOfVisits;
    }


}
