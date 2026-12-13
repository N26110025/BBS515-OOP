package basvurutakip;

// RuntimeException'dan türettim, kural ihlallerinde fırlatıyorum.
public class GecersizIslemException extends RuntimeException {

    public GecersizIslemException(String mesaj) {
        super(mesaj);
    }
}
