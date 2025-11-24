package pl.kurs.zad4.model;

import java.util.Objects;

public class Kwadrat extends Figura {

    private final int a;

    public Kwadrat(int numer, int a) {
        super(numer);
        if (a <= 0) {
            throw new IllegalArgumentException("Bok kwadratu musi być > 0");
        }
        this.a = a;
    }

    public Kwadrat(int a) {
        super(0);
        if (a <= 0) {
            throw new IllegalArgumentException("Bok kwadratu musi być > 0");
        }
        this.a = a;
    }

    public static Kwadrat getFromFields(String[] fields) {
        int a = Integer.parseInt(fields[1]);
        return new Kwadrat(a);
    }

    @Override
    public double obliczPole() {
        return a * a;
    }

    @Override
    public double obliczObwod() {
        return 4 * a;
    }

    @Override
    protected String nazwa() {
        return "Kwadrat";
    }

    @Override
    protected String opis() {
        return "Kwadrat o boku " + a;
    }

    @Override
    protected String typFigury() {
        return "Kwadrat";
    }

    @Override
    public String doZapisaniaWPliku() {
        return nazwa() + ";" + a;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Kwadrat kwadrat = (Kwadrat) o;
        return a == kwadrat.a;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(a);
    }
}
