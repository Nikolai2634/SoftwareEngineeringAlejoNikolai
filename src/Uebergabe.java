public class Uebergabe {
    private UebergabeArt art;
    private String datum;
    private Nutzer verleiher;
    private Nutzer finder;
    private Treffer gegenstand;

    public Uebergabe(UebergabeArt art, String datum, Nutzer verleiher, Nutzer finder, Treffer gegenstand) {
        this.art = art;
        this.datum = datum;
        this.verleiher = verleiher;
        this.finder = finder;
        this.gegenstand = gegenstand;
    }

    public void anBestimmen() {
        // Offene Fachregel: Die konkrete Zuteilung ist im Diagramm nicht festgelegt.
    }

    public void bestaetigen() {
        // Offene Fachregel: Der Bestätigungsablauf ist im Diagramm nicht festgelegt.
    }

    public UebergabeArt getArt() {
        return art;
    }

    public String getDatum() {
        return datum;
    }
}
