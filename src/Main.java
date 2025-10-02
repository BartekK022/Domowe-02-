import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        // wylosuj 10 liczb do tablicy
        int[] wylosowaneLiczby = wylosujLiczbyDoTablicy(10);
        wypiszTablice(wylosowaneLiczby);

        // wylosuj 10 liczb bez powtórzeń (ArrayList)
        ArrayList<Integer> bezPowtorzen = losujLiczbyBezPowtorzen(10);
        System.out.println("\nWylosowane bez powtórzeń: " + bezPowtorzen);
    }

    static ArrayList<Integer> losujLiczbyBezPowtorzen(int ileLiczb) {
        Random random = new Random();
        ArrayList<Integer> wylosowaneLiczby = new ArrayList<>();
        for (int i = 0; i < ileLiczb; i++) {   //  poprawione
            int liczba = random.nextInt(100) + 1;
            while (wylosowaneLiczby.contains(liczba)) {
                liczba = random.nextInt(100) + 1;
            }
            wylosowaneLiczby.add(liczba);
        }
        return wylosowaneLiczby;
    }

    static void wypiszTablice(int[] tablica) {
        System.out.println("Wylosowane liczby (tablica):");
        for (int elementTablicy : tablica) {
            System.out.print(elementTablicy + ", ");
        }
        System.out.println();
    }

    static int[] wylosujLiczbyDoTablicy(int ileLiczb) {
        Random random = new Random();
        int[] tablicaLosowych = new int[ileLiczb];
        for (int i = 0; i < tablicaLosowych.length; i++) {
            tablicaLosowych[i] = random.nextInt(100) + 1;
        }
        return tablicaLosowych;
    }
}
