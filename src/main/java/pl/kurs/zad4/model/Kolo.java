package pl.kurs.zad4.model;

import java.util.Objects;

public class Kolo extends Figura {

    private final int r;

    public Kolo(int numer, int r) {
        super(numer);
        if (r <= 0) {
            throw new IllegalArgumentException("Promień koła musi być > 0");
        }
        this.r = r;
    }

    public Kolo(int r) {
        super(0);
        if (r <= 0) {
            throw new IllegalArgumentException("Promień koła musi być > 0");
        }
        this.r = r;
    }

    public static Kolo getFromFields(String[] fields) {
        int r = Integer.valueOf(fields[1]);
        return new Kolo(r);
    }

    @Override
    public double obliczPole() {
        return Math.PI * r * r;
    }

    @Override
    public double obliczObwod() {
        return 2 * Math.PI * r;
    }

    @Override
    protected String nazwa() {
        return "Koło";
    }

    @Override
    protected String opis() {
        return nazwa() + " o promienu " + r;
    }

    @Override
    protected String typFigury() {
        return "Koło";
    }

    @Override
    public String doZapisaniaWPliku() {
        return nazwa() + ";" + r;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Kolo kolo = (Kolo) o;
        return r == kolo.r;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(r);
    }
}
