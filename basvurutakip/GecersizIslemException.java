package basvurutakip;

// RuntimeException'dan türettim, kural bozulunca bu hatayı veriyorum.
public class GecersizIslemException extends RuntimeException {

    public GecersizIslemException(String mesaj) {
        super(mesaj);
    }
}
