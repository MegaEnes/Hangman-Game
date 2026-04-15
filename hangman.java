import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class hangman {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("**************Willkommen zum Hangman Spiel****************");
        int spielerauswahl;
        System.out.print("1 spieler oder 2. spieler?");
        spielerauswahl = scanner.nextInt();
        scanner.nextLine();

        if (spielerauswahl == 2) {
            String gesuchtesWort;
            gesuchtesWort = wortermitteln(scanner);
            wortrausschreiben(gesuchtesWort, scanner);

        } else if (spielerauswahl == 1) {
            String[] woerter = ladeWoerterAusDatei();

            if (woerter.length > 0) {
                Random random = new Random();
                String zufallswort = woerter[random.nextInt(woerter.length)];
                wortrausschreiben(zufallswort, scanner);
            } else {
                System.out.println("Es konnten keine Wörter geladen werden.");
            }
        }

        scanner.close();
    }

    public static int spiel1er(String[] gesuchtesWort, String[] anzeige, Scanner scanner) {
        boolean gefunden, fertig;
        fertig = false;
        int fertigzahler;
        int zahler = 0;
        String suche;

        while (zahler < 6 && !fertig) {
            gefunden = false;
            System.out.println("Gib deinen Vermuteten Buchstaben ein: ");
            suche = scanner.nextLine();

            for (int i = 0; i < gesuchtesWort.length; i++) {
                if ((suche.toLowerCase()).equals(gesuchtesWort[i].toLowerCase())) {
                    anzeige[i] = suche;
                    gefunden = true;
                }
            }

            fertigzahler = 0;

            for (int q = 0; q < anzeige.length; q++) {
                System.out.print(anzeige[q].toLowerCase() + " ");
                if ((anzeige[q].toLowerCase()).equals(gesuchtesWort[q].toLowerCase())) {
                    fertigzahler++;
                }
            }

            System.out.println(" \n ");

            if (fertigzahler == gesuchtesWort.length) {
                fertig = true;
            }

            if (!gefunden) {
                zahler++;
                animation(zahler);
                System.out.println("Das war leider nicht Richtig!!!");
                System.out.println("");
            }
        }

        return zahler;
    }

    public static void animation(int i) {

        if (i == 1) {
            System.out.println("  O");
            System.out.println("\n");
        } 
        else if (i == 2) {
            System.out.println("  O");
            System.out.println("  |");
            System.out.println("\n");
        } 
        else if (i == 3) {
            System.out.println("  O");
            System.out.println(" /|");
            System.out.println("\n");
        } 
        else if (i == 4) {
            System.out.println("  O");
            System.out.println(" /|\\");
            System.out.println("\n");
        } 
        else if (i == 5) {
            System.out.println("  O");
            System.out.println(" /|\\");
            System.out.println(" /");
            System.out.println("\n");
        } 
        else if (i == 6) {
            System.out.println("  O");
            System.out.println(" /|\\");
            System.out.println(" / \\");
            System.out.println("\n");
        }
    }

    public static String wortermitteln(Scanner scanner) {
        System.out.println("Welches Wort soll gespielt werden?");
        return scanner.nextLine();
    }

    public static void wortrausschreiben(String gesuchtesWort, Scanner scanner) {
        int versuche;
        String[] gesuchtesWortArr = gesuchtesWort.split("");
        String[] anzeige = new String[gesuchtesWort.length()];

        for (int i = 0; i < anzeige.length; i++) {
            anzeige[i] = "_ ";
            System.out.print(" ");
        }

        for (int i = 0; i < anzeige.length; i++) {
            System.out.print(anzeige[i]);
        }

        versuche = spiel1er(gesuchtesWortArr, anzeige, scanner);

        if (versuche >= 6) {
            System.out.println("");
            System.out.println("Sorry du hast verloren. Das Wort war: " + gesuchtesWort);
        } else {
            System.out.println("");
            System.out.println("Glückwunsch du hast es mit " + versuche + " fehlern erraten");
        }
    }

    public static String[] ladeWoerterAusDatei() {
        ArrayList<String> liste = new ArrayList<>();

        try {
            File datei = new File("hangmanworter.txt");
            Scanner dateiScanner = new Scanner(datei);

            while (dateiScanner.hasNextLine()) {
                String wort = dateiScanner.nextLine();
                if (!wort.isEmpty()) {
                    liste.add(wort);
                }
            }

            dateiScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("Die Datei wurde nicht gefunden!");
        }

        return liste.toArray(new String[0]);
    }
}