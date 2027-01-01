import java.time.LocalDate;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) {
        // Sämtliche Beispielangaben sind Demo-Daten, keine fachlichen Vorgaben.
        Nutzer nutzer = new Nutzer("Alex Beispiel", "alex@example.test", "0123456789", "E-Mail");
        Fundsache fundsache = new Fundsache("Schlüssel", "Ein einzelner Schlüssel", "silber", "blauer Anhänger", "");
        Fundmeldung fundmeldung = new Fundmeldung(
                nutzer,
                fundsache,
                "Bibliothek",
                "F-001",
                LocalDate.of(2026, 11, 25),
                LocalTime.of(10, 30),
                "nicht angegeben",
                "Abholung",
                Status.OFFEN);
        Verlustmeldung verlustmeldung = new Verlustmeldung(
                nutzer,
                "V-001",
                "Bibliothek",
                "25.11.2026",
                "Abholung",
                "blauer Anhänger",
                1.0,
                "silber",
                "Schlüssel",
                Status.OFFEN);

        fundmeldung.statusÄndern(Status.MOEGLICHER_TREFFER);
        verlustmeldung.statusÄndern(Status.OFFEN);

        Matching matching = new Matching(1, true, true, 100.0);
        matching.berechnen();
        Treffer treffer = new Treffer(1001, 100, TrefferStatus.MOEGLICH);
        treffer.bestaetigen();
        Uebergabe uebergabe = new Uebergabe(
                UebergabeArt.FUNDBUERO,
                "26.11.2026",
                null,
                nutzer,
                treffer);
        uebergabe.bestaetigen();

        System.out.println("Fundmeldung " + fundmeldung.getFundnummer()
                + " beschreibt Fundsache: " + fundsache.getGegenstandsart());
        System.out.println("Fundmeldung-Status: " + fundmeldung.getStatus());
        System.out.println("Verlustmeldung-Status: " + verlustmeldung.getStatus());
        System.out.println("Matching-Übereinstimmung: " + matching.getMatchUebereinstimmung());
        System.out.println("Treffer-Status: " + treffer.getStatus());
        System.out.println("Übergabeart: " + uebergabe.getArt());
    }
}
