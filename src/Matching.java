public class Matching {
    private int matchcode;
    private boolean gegenstandMitId;
    private boolean fundDatumVorVerlust;
    private double matchUebereinstimmung;

    public Matching(int matchcode) {
        this.matchcode = matchcode;
    }

    public Matching(
            int matchcode,
            boolean gegenstandMitId,
            boolean fundDatumVorVerlust,
            double matchUebereinstimmung) {
        this.matchcode = matchcode;
        this.gegenstandMitId = gegenstandMitId;
        this.fundDatumVorVerlust = fundDatumVorVerlust;
        this.matchUebereinstimmung = matchUebereinstimmung;
    }

    public void berechnen() {
        // Demo-Berechnung: Das Diagramm legt keine fachliche Formel fest.
        int punkte = (gegenstandMitId ? 1 : 0) + (fundDatumVorVerlust ? 1 : 0);
        matchUebereinstimmung = punkte * 50.0;
    }

    public int getMatchcode() {
        return matchcode;
    }

    public double getMatchUebereinstimmung() {
        return matchUebereinstimmung;
    }

    public boolean isGegenstandMitId() {
        return gegenstandMitId;
    }

    public boolean isFundDatumVorVerlust() {
        return fundDatumVorVerlust;
    }
}
