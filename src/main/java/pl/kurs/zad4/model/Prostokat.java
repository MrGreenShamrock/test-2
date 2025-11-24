package pl.kurs.zad4.model;

import java.util.Objects;

public class Prostokat extends Figura {

    private final int a;
    private final int b;

    public Prostokat(int numer, int a, int b) {
        super(numer);
        if (a <= 0 || b <= 0) {
            throw new IllegalArgumentException("Boki prostokąta muszą być > 0");
        }
        this.a = a;
        this.b = b;
    }

    public Prostokat(int a, int b) {
        super(0);
        if (a <= 0 || b <= 0) {
            throw new IllegalArgumentException("Boki prostokąta muszą być > 0");
        }
        this.a = a;
        this.b = b;
    }

    public static Prostokat getFromFields(String[] fields) {
        int a = Integer.valueOf(fields[1]);
        int b = Integer.valueOf(fields[2]);
        return new Prostokat(a, b);
    }


    @Override
    public double obliczPole() {
        return a * b;
    }

    @Override
    public double obliczObwod() {
        return 2 * (a + b);
    }

    @Override
    protected String nazwa() {
        return "Prostokat";
    }

    @Override
    protected String opis() {
        return nazwa() + " o bokach " + a + "x" + b;
    }

    @Override
    protected String typFigury() {
        return "Prostokat";
    }

    @Override
    public String doZapisaniaWPliku() {
        return nazwa() + ";" + a + ";" + b;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Prostokat prostokat = (Prostokat) o;
        return a == prostokat.a && b == prostokat.b;
    }

    @Override
    public int hashCode() {
        return Objects.hash(a, b);
    }
}
