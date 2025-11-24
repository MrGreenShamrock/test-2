package pl.kurs.zad4.model;

public abstract class Figura {

    private static int nastepnyNumer = 1;
    private final int numer;

    protected Figura(int numer) {
        this.numer = numer;
    }

    public int getNumer() {
        return numer;
    }

    public abstract double obliczPole();
    public abstract double obliczObwod();
    protected abstract String nazwa();
    protected abstract String opis();
    protected abstract String typFigury();

    public static Figura stworzKolo(int r) {
        return new Kolo(nadajNumber(), r);
    }

    public static Figura stworzKwadrat(int a) {
        return new Kwadrat(nadajNumber(), a);
    }

    public static Figura stworzProstokat(int a, int b) {
        return new Prostokat(nadajNumber(), a, b);
    }

    private static int nadajNumber() {
        return nastepnyNumer++;
    }

    @Override
    public String toString() {
        String prefix = (numer > 0) ? "Figura nr " + numer + ": " : "Figura nr 0: ";
        return prefix + opis();
    }

    public String doZapisaniaWPliku() {
        return typFigury() + "; " + opis();
    }
}
