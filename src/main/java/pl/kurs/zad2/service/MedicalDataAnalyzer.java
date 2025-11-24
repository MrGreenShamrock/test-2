package pl.kurs.zad2.service;

import pl.kurs.zad2.model.Doctor;
import pl.kurs.zad2.model.Patient;
import pl.kurs.zad2.model.Visit;

public class MedicalDataAnalyzer {

    public static Doctor findDoctorWithMostVisits(Doctor[] doctors, int doctorsCounter) {
        if (doctors == null || doctorsCounter == 0) {
            return null;
        }

        Doctor doctorWithMostVisits = null;
        int maxVisits = 0;

        for (int i = 0; i < doctorsCounter; i++) {

            Doctor doctor = doctors[i];
            if (doctor != null && doctor.getVisits() != null) {
                int visitCounter = doctor.getVisits().length;

                if (visitCounter > maxVisits) {
                    maxVisits = visitCounter;
                    doctorWithMostVisits = doctor;
                }
            }
        }
        return doctorWithMostVisits;
    }

    public static Patient findPatientWithMostVisits(Patient[] patients, int patientsCounter) {
        if (patients == null || patientsCounter == 0) {
            return null;
        }

        Patient patientWithMostVisits = null;
        int maxVisits = 0;

        for (int i = 0; i < patientsCounter; i++) {

            Patient patient = patients[i];
            if (patient != null && patient.getVisits() != null) {
                int visitCounter = patient.getVisits().length;

                if (visitCounter > maxVisits) {
                    maxVisits = visitCounter;
                    patientWithMostVisits = patient;
                }
            }
        }
        return patientWithMostVisits;
    }

    public static String findYearWithMostVisitsForPatient(Visit[] visits, int visitsCounter) {
        if (visits == null || visitsCounter == 0) {
            return null;
        }
        String yearWithMostVisits = null;
        int maxCounter = 0;
        String[] years = new String[visitsCounter];
        int[] visitCounts = new int[visitsCounter];
        int uniqueCounter = 0;

        for (int i = 0; i < visitsCounter; i++) {
            if (visits[i] != null) {
                String date = visits[i].getVisitDate();
                String year = visits[i].getYearFromDate(date);
                boolean match = false;

                for (int j = 0; j < uniqueCounter; j++) {
                    if (years[j].equals(year)) {
                        visitCounts[j]++;
                        match = true;
                        break;
                    }
                }
                if (!match) {
                    years[uniqueCounter] = year;
                    visitCounts[uniqueCounter] = 1;
                    uniqueCounter++;
                }
            }
        }

        for (int i = 0; i < uniqueCounter; i++) {
            if (visitCounts[i] > maxCounter) {
                maxCounter = visitCounts[i];
                yearWithMostVisits = years[i];
            }
        }

        return yearWithMostVisits;
    }

    public static Doctor[] getTop5OldestDoctors(Doctor[] doctors, int doctorsCounter) {
        if (doctors == null || doctorsCounter == 0) {
            return null;
        }

        Doctor[] copy = new Doctor[doctorsCounter];
        for (int i = 0; i < doctorsCounter; i++) {
            copy[i] = doctors[i];
        }

        bubbleSortForTop5OldestDoctors(copy, doctorsCounter);

        int top = doctorsCounter < 5 ? doctorsCounter : 5;
        Doctor[] result = new Doctor[top];
        for (int i = 0; i < top; i++) {
            result[i] = copy[i];
        }
        return result;
    }

    public static Doctor[] getTop5DoctorsWithMostVisits(Doctor[] doctors, int doctorsCounter) {
        if (doctors == null || doctorsCounter == 0) {
            return null;
        }

        Doctor[] copy = new Doctor[doctorsCounter];
        for (int i = 0; i < doctorsCounter; i++) {
            copy[i] = doctors[i];
        }

        bubbleSortTop5DoctorsWithMostVisits(copy, doctorsCounter);

        int top = doctorsCounter < 5 ? doctorsCounter : 5;
        int limit = extendLimitForTies(copy, doctorsCounter, top);

        Doctor[] result = new Doctor[limit];
        for (int i = 0; i < limit; i++) {
            result[i] = copy[i];
        }

        return result;
    }

    public static String findSpecializationWithMostVisits(Doctor[] doctors, int doctorsCounter) {
        if (doctors == null || doctorsCounter == 0) {
            return null;
        }

        String[] specialties = new String[doctorsCounter];
        int[] visitCounts = new int[doctorsCounter];
        int uniqueCounter = 0;

        for (int i = 0; i < doctorsCounter; i++) {
            Doctor doctor = doctors[i];
            if (doctor == null) {
                continue;
            }
            String specialty = doctor.getSpecialty();
            if (specialty == null) {
                continue;
            }

            int visitCounter = getVisitCount(doctor);

            boolean match = false;
            for (int j = 0; j < uniqueCounter; j++) {
                if (specialties[j].equalsIgnoreCase(specialty)) {
                    visitCounts[j] += visitCounter;
                    match = true;
                    break;
                }
            }
            if (!match) {
                specialties[uniqueCounter] = specialty;
                visitCounts[uniqueCounter] = visitCounter;
                uniqueCounter++;
            }
        }


        String specializationWithMostVisits = null;
        int maxCounter = 0;

        for (int i = 0; i < uniqueCounter; i++) {
            if (visitCounts[i] > maxCounter) {
                maxCounter = visitCounts[i];
                specializationWithMostVisits = specialties[i];
            }
        }
        return specializationWithMostVisits;
    }

    public static Patient[] findPatientsWithMin5Doctors(Patient[] patients, int patientsCounter) {
        if (patients == null || patientsCounter == 0) {
            return null;
        }

        Patient[] temp = new Patient[patientsCounter];
        int counter = 0;

        for (int i = 0; i < patientsCounter; i++) {
            if (patients[i] != null) {

                Visit[] visits = patients[i].getVisits();
                if (visits != null) {

                    Doctor[] uniqueDoctors = new Doctor[visits.length];
                    int uniqueCounter = 0;

                    for (int k = 0; k < visits.length; k++) {
                        Doctor d = visits[k].getDoctor();
                        if (d != null) {
                            boolean match = false;

                            for (int j = 0; j < uniqueCounter; j++) {
                                if (uniqueDoctors[j].equals(d)) {
                                    match = true;
                                    break;
                                }
                            }
                            if (!match) {
                                uniqueDoctors[uniqueCounter++] = d;
                            }
                        }

                        if (uniqueCounter >= 5) {
                            temp[counter++] = patients[i];
                        }
                    }
                }
            }
        }
        Patient[] result = new Patient[counter];
        for (int i = 0; i < counter; i++) {
            result[i] = temp[i];
        }
        return result;
    }


    public static Doctor[] findDoctorsWithOnePatient(Doctor[] doctors, int doctorsCounter) {
        if (doctors == null || doctorsCounter == 0) {
            return null;
        }

        Doctor[] temp = new Doctor[doctorsCounter];
        int counter = 0;

        for (int i = 0; i < doctorsCounter; i++) {
            if (doctors[i] != null) {
                Visit[] visits = doctors[i].getVisits();
                if (visits == null || visits.length == 0) {
                    continue;
                }

                Patient[] uniquePatients = new Patient[visits.length];
                int uniqueCounter = 0;

                for (int k = 0; k < visits.length; k++) {
                    Patient p = visits[k].getPatient();
                    if (p != null) {
                        boolean match = false;

                        for (int j = 0; j < uniqueCounter; j++) {
                            if (uniquePatients[j].equals(p)) {
                                match = true;
                                break;
                            }
                        }
                        if (!match) {
                            uniquePatients[uniqueCounter++] = p;
                        }
                    }
                }
                if (uniqueCounter == 1) {
                    temp[counter++] = doctors[i];
                }
            }
        }

        Doctor[] result = new Doctor[counter];
        for (int i = 0; i < counter; i++) {
            result[i] = temp[i];
        }
        return result;
    }


    private static void bubbleSortForTop5OldestDoctors(Doctor[] doctors, int doctorsCounter) {
        for (int i = 0; i < doctorsCounter - 1; i++) {
            for (int j = 0; j < doctorsCounter - 1 - i; j++) {

                String d1 = doctors[j].getBirthDate();
                String d2 = doctors[j + 1].getBirthDate();

                if (d1 == null || d2 == null) {
                    continue;
                }

                if (d1.compareTo(d2) > 0) {
                    Doctor temp = doctors[j];
                    doctors[j] = doctors[j + 1];
                    doctors[j + 1] = temp;
                }
            }
        }
    }


    private static void bubbleSortTop5DoctorsWithMostVisits(Doctor[] doctors, int doctorsCounter) {
        for (int i = 0; i < doctorsCounter - 1; i++) {
            for (int j = 0; j < doctorsCounter - 1 - i; j++) {

                int v1 = getVisitCount(doctors[j]);
                int v2 = getVisitCount(doctors[j + 1]);

                if (v1 < v2) {
                    Doctor temp = doctors[j];
                    doctors[j] = doctors[j + 1];
                    doctors[j + 1] = temp;
                }
            }
        }
    }

    private static int extendLimitForTies(Doctor[] doctors, int doctorsCounter, int baseLimit) {
        if (doctors == null || doctorsCounter == 0 || baseLimit == 0) {
            return baseLimit;
        }

        int targetVisits = getVisitCount(doctors[baseLimit - 1]);
        int finalLimit = baseLimit;

        for (int i = baseLimit; i < doctorsCounter; i++) {
            int visitsCounter = 0;
            if (doctors[i] != null && doctors[i].getVisits() != null) {
                visitsCounter = doctors[i].getVisits().length;
            }
            if (visitsCounter == targetVisits) {
                finalLimit++;
            } else {
                break;
            }
        }
        return finalLimit;
    }

    private static int getVisitCount(Doctor doctor) {
        if (doctor == null) {
            return 0;
        }
        Visit[] visits = doctor.getVisits();
        return visits == null ? 0 : visits.length;
    }
}
