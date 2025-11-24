package pl.kurs.zad3.model;

public class Student extends Person {
    private String group;
    private double scholarship;

    public Student(String name, String surname, String pesel, String city, String group, double scholarship) {
        super(name, surname, pesel, city);
        this.group = group;
        if (scholarship < 0) {
            throw new IllegalArgumentException("scholarship should be > 0");
        }
        this.scholarship = scholarship;
    }

    public static Student getFromFields(String[] fields) {
        if (fields.length < 7) {
            throw new IllegalArgumentException("Invalid student data format");
        }
        return new Student(fields[1], fields[2], fields[3], fields[4], fields[5], Double.valueOf(fields[6]));
    }

    @Override
    public double getIncome() {
        return scholarship;
    }

    @Override
    protected String getTypeToSaveInFile() {
        return "Student";
    }

    @Override
    public String toSaveInFile() {
        return super.toSaveInFile() + ";" + group + ";" + scholarship;
    }

    @Override
    public String toString() {
        return super.toString() +
                ", group='" + group + '\'' +
                ", scholarship=" + scholarship +
                '}';
    }
}
