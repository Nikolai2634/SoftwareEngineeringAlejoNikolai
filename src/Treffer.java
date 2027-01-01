import java.time.LocalDateTime;

public class Treffer {
    private int trefferReferenz;
    private int uebereinstellungsGrad;
    private TrefferStatus status;
    private LocalDateTime erstellDatum;

    public Treffer(int trefferReferenz) {
        this(trefferReferenz, 0, TrefferStatus.MOEGLICH);
    }

    public Treffer(int trefferReferenz, int uebereinstellungsGrad, TrefferStatus status) {
        this.trefferReferenz = trefferReferenz;
        this.uebereinstellungsGrad = uebereinstellungsGrad;
        this.status = status;
        this.erstellDatum = LocalDateTime.now();
    }

    public void bestaetigen() {
        status = TrefferStatus.BESTAETIGT;
    }

    public void ablehnen() {
        status = TrefferStatus.ABGEBROCHEN;
    }

    public int getTrefferReferenz() {
        return trefferReferenz;
    }

    public TrefferStatus getStatus() {
        return status;
    }

    public LocalDateTime getErstellDatum() {
        return erstellDatum;
    }
}
