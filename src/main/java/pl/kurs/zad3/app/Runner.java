package pl.kurs.zad3.app;


import pl.kurs.zad3.model.Employee;
import pl.kurs.zad3.model.Person;
import pl.kurs.zad3.model.Student;
import pl.kurs.zad3.service.PersonService;

import java.io.File;
import java.util.Arrays;

public class Runner {

    public static void main(String[] args) throws Exception {

        Student student1 = new Student("Waldemar", "Kowal","01211309876", "Gdańsk", "Grupa II", 5000.0);
        Student student2 = new Student("Ilona", "Cyrankowska","06281498876", "Warszawa", "Grupa III", 5500.0);

        Employee employee1 = new Employee("Sylwia", "Lewandowska", "55042256786", "Wrocław", "Urolog", 9000.0);
        Employee employee2 = new Employee("Jacek", "Olejnik", "60072388766", "Zamość", "Pediatra", 7500.0);
        //Employee employee3 = null;

        Person[] persons = {student1, student2, employee1, employee2};
        //Person[] persons = new Person[0];

        System.out.println("PersonService.findMaxIncome(persons) = " + PersonService.findMaxIncome(persons));
        System.out.println("PersonService.countFemales(persons) = " + PersonService.countFemales(persons));

        File file = new File("src/main/resources/persons.txt");

        PersonService.exportPersonsToFile(persons,file);

        Person[] loadedPersons = PersonService.loadPersonsFromFile(file);
        System.out.println("Arrays.toString(loadedPersons) = " + Arrays.toString(loadedPersons));


    }
}
