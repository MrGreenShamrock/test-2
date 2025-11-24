package pl.kurs.zad3.service;

import pl.kurs.zad3.model.Employee;
import pl.kurs.zad3.model.Gender;
import pl.kurs.zad3.model.Person;
import pl.kurs.zad3.model.Student;

import java.io.*;

public class PersonService {

    public PersonService() {
    }

    public static Person findMaxIncome(Person[] persons) {
        if (persons == null || persons.length == 0) {
            return null;
            //throw new IllegalArgumentException("Tablica nie może być null / 0");
        }
        Person maxPerson = null;
        double maxIncome = 0;

        for (int i = 0; i < persons.length; i++) {
            Person p = persons[i];
            if (p != null && p.getIncome() > maxIncome) {
                maxPerson = p;
                maxIncome = p.getIncome();
            }
        }
        return maxPerson;
    }

    public static int countFemales(Person[] persons) {
        if (persons == null || persons.length == 0) {
            return 0;
        }
        int matches = 0;
        for (int i = 0; i < persons.length; i++) {
            if (persons[i] != null && persons[i].getGender() == Gender.FEMALE) {
                matches++;
            }
        }
        return matches;
    }

    public static void exportPersonsToFile(Person[] persons, File file) throws IOException {

        try (

                PrintWriter printWriter = new PrintWriter(new FileOutputStream(file))

        ) {
            for (int i = 0; i < persons.length; i++) {
                if (persons[i] != null) {
                    printWriter.println(persons[i].toSaveInFile());
                }
            }
        }
    }

    public static Person[] loadPersonsFromFile(File file) throws IOException {
        int counter = 0;

        try (

                BufferedReader readerCounter = new BufferedReader(new InputStreamReader(new FileInputStream(file)))

        ) {
            String line;
            while ((line = readerCounter.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    counter++;
                }
            }
        }

        Person[] result = new Person[counter];
        int index = 0;

        try (

                BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(file)))

        ) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] fields = line.split(";");
                if (fields.length < 5) {
                    continue;
                }
                String type = fields[0];
                if ("Student".equals(type)) {
                    result[index++] = Student.getFromFields(fields);
                } else if ("Employee".equals(type)) {
                    result[index++] = Employee.getFromFields(fields);
                } else {
                    System.out.println("Unknown type of Person " + type);
                }
            }
        }
        return result;
    }


}
