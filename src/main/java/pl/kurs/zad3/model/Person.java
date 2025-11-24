package pl.kurs.zad3.model;

public abstract class Person {
    private String name;
    private String surname;
    private String pesel;
    private String city;

    public Person(String name, String surname, String pesel, String city) {
        this.name = name;
        this.surname = surname;
        this.pesel = pesel;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getPesel() {
        return pesel;
    }

    public String getCity() {
        return city;
    }

    public Gender getGender() {
        if (pesel == null || pesel.length() != 11) {
            return Gender.UNKNOWN;
        }
        int genderDigit = Character.digit(pesel.charAt(9), 10);
        return (genderDigit % 2 == 0)  ? Gender.FEMALE : Gender.MALE;
    }

    public abstract double getIncome();
    protected abstract String getTypeToSaveInFile();

    public String toSaveInFile() {
        return getTypeToSaveInFile() + ";" + name + ";" + surname + ";" + pesel + ";" + city;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", pesel='" + pesel + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}
