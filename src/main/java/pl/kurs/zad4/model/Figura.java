package pl.kurs.zad4.model;

public abstract class Figura {

    private static int nastepnyNumer = 1;
    private  int numer = 0;

    protected Figura() {
    }

    void nadajNumerSekwencyjny() {
        this.numer = nastepnyNumer++;
    }

    public abstract double obliczPole();
    public abstract double obliczObwod();
    protected abstract String nazwa();
    protected abstract String opis();
    protected abstract String typFigury();

    public static Kolo stworzKolo(int r) {
        Kolo kolo = new Kolo(r);
        kolo.nadajNumerSekwencyjny();
        return kolo;
    }

    public static Kwadrat stworzKwadrat(int a) {
        Kwadrat kwadrat = new Kwadrat(a);
        kwadrat.nadajNumerSekwencyjny();
        return kwadrat;
    }

    public static Prostokat stworzProstokat(int a, int b) {
        Prostokat prostokat = new Prostokat(a,b);
        prostokat.nadajNumerSekwencyjny();
        return prostokat;
    }

    @Override
    public String toString() {
        String prefix = (numer > 0) ? "Figura nr " + numer + ": " : "";
        return prefix + opis();
    }

    public String doZapisaniaWPliku() {
        return typFigury() + "; " + opis();
    }
}
