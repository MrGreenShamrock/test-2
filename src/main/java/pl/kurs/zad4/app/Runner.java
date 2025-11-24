package pl.kurs.zad4.app;

import pl.kurs.zad4.model.Figura;
import pl.kurs.zad4.model.Kolo;
import pl.kurs.zad4.model.Kwadrat;
import pl.kurs.zad4.model.Prostokat;
import pl.kurs.zad4.service.FiguraService;

import java.io.File;
import java.util.Arrays;
import java.util.List;

public class Runner {

    public static void main(String[] args) throws Exception {


        List<Figura> figury = Arrays.asList(
                Figura.stworzKwadrat(10),
                Figura.stworzKolo(20),
                Figura.stworzProstokat(10, 20)
        );

        for (Figura f : figury) {
            System.out.println(f);
        }

        System.out.println(figury.contains(new Kwadrat(10)));

        Figura kolo = new Kolo(20);
        Figura kwadrat = new Kwadrat(10);
        Figura prostokat = new Prostokat(10, 20);

        Figura[] figuras = {kolo, kwadrat, prostokat};

        System.out.println("znajdzFigureZNajwiekszymObwodem(figuras) = " + znajdzFigureZNajwiekszymObwodem(figuras));
        System.out.println("znajdzFigureZNajwiekszymPolem(figuras) = " + znajdzFigureZNajwiekszymPolem(figuras));

        File plik = new File("src/main/resources/figury.txt");

        FiguraService.zapiszFiguryDoPliku(figuras, plik);
        Figura[] wczytaneFigury = FiguraService.wczytajFiguryZPliku(plik);
        System.out.println("Arrays.toString(wczytaneFigury) = " + Arrays.toString(wczytaneFigury));


    }

    static Figura znajdzFigureZNajwiekszymObwodem(Figura[] figuras) {
        Figura max = null;
        double maxObwod = -1;
        for (int i = 0; i < figuras.length; i++) {
            Figura f = figuras[i];
            if (f != null && f.obliczObwod() > maxObwod) {
                max = f;
                maxObwod = f.obliczObwod();
            }
        }
        return max;
    }

    static Figura znajdzFigureZNajwiekszymPolem(Figura[] figuras) {
        Figura max = null;
        double maxPole = -1;
        for (int i = 0; i < figuras.length; i++) {
            Figura f = figuras[i];
            if (f != null && f.obliczPole() > maxPole) {
                max = f;
                maxPole = f.obliczPole();
            }
        }
        return max;
    }

}
