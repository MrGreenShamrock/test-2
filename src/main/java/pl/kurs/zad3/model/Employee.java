package pl.kurs.zad3.model;

public class Employee extends Person {
    private String position;
    private double salary;

    public Employee(String name, String surname, String pesel, String city, String position, double salary) {
        super(name, surname, pesel, city);
        this.position = position;
        if (salary < 0) {
            throw new IllegalArgumentException("salary should be > 0");
        }
        this.salary = salary;
    }

    public static Employee getFromFields(String[] fields) {
        if (fields.length < 7) {
            throw new IllegalArgumentException("Invalid employee data format");
        }
        return new Employee(fields[1], fields[2], fields[3], fields[4], fields[5], Double.valueOf(fields[6]));
    }

    @Override
    public double getIncome() {
        return salary;
    }

    @Override
    protected String getTypeToSaveInFile() {
        return "Employee";
    }

    @Override
    public String toSaveInFile() {
        return super.toSaveInFile() + ";" + position + ";" + salary;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", position='" + position + '\'' +
                ", salary=" + salary +
                '}';
    }
}
