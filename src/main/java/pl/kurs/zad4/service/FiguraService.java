package pl.kurs.zad4.service;

import pl.kurs.zad4.model.Figura;
import pl.kurs.zad4.model.Kolo;
import pl.kurs.zad4.model.Kwadrat;
import pl.kurs.zad4.model.Prostokat;

import java.io.*;

public class FiguraService {

    public FiguraService() {
    }

    public static void zapiszFiguryDoPliku(Figura[] figuras, File plik) throws IOException {

        try (

                PrintWriter printWriter = new PrintWriter(new FileOutputStream(plik))

        ) {
            for (int i = 0; i < figuras.length; i++) {
                if (figuras[i] != null) {
                    printWriter.println(figuras[i].doZapisaniaWPliku());
                }
            }
        }
    }

    public static Figura[] wczytajFiguryZPliku(File plik) throws IOException {
        int counter = 0;

        try (

                BufferedReader readerCounter = new BufferedReader(new FileReader(plik))

        ) {
            String line;
            while ((line = readerCounter.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    counter++;
                }
            }
        }

        Figura[] result = new Figura[counter];
        int index = 0;

        try (

                BufferedReader reader = new BufferedReader(new InputStreamReader(new FileInputStream(plik)))

        ) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] fields = line.split(";");
                if (fields.length < 2) {
                    System.out.println("NIepoprawny format: " + line);
                    continue;
                }
                String type = fields[0];
                switch (type) {
                    case "Prostokat" -> result[index++] = Prostokat.getFromFields(fields);
                    case "Kwadrat" -> result[index++] = Kwadrat.getFromFields(fields);
                    case "Koło" -> result[index++] = Kolo.getFromFields(fields);
                    default -> System.out.println("Brak takiego typu: " + type);
                    }
                }
            }

        return result;
    }

}
