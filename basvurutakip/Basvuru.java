package basvurutakip;

// abstract sınıf yaptım, doğrudan nesnesi oluşturulamıyor.
public abstract class Basvuru implements IBasvuruIslemleri {

    private static final int ACIKLAMA_MAX = 200;

    private String numara;
    private Musteri musteri;
    private String aciklama;
    private BasvuruDurumu durum;
    private String gerekce;

    public Basvuru(Musteri musteri, String aciklama) {
        if (aciklama.trim().isEmpty()) {
            throw new GecersizIslemException("Kısa açıklama boş olamaz.");
        }
        if (aciklama.trim().length() > ACIKLAMA_MAX) {
            throw new GecersizIslemException("Kısa açıklama en fazla 200 karakter olabilir.");
        }
        this.musteri = musteri;
        this.aciklama = aciklama.trim();
        this.durum = BasvuruDurumu.ALINDI;
        this.gerekce = "";
    }

    // abstract metot: her alt sınıf birim adını kendisi yazıyor.
    public abstract String getTurAdi();

    // abstract metot: her alt sınıf kendi açıklamasını yazıyor.
    public abstract String aciklamaGetir();

    // Numarayı en sonda, bütün kontroller geçince veriyorum.
    protected void numaraVer(String numara) {
        this.numara = numara;
    }

    protected String ortakBilgi() {
        String metin = "[" + numara + "] " + getTurAdi() + " | Durum: " + durum
                + " | Müşteri: " + musteri.getAd() + " " + musteri.getSoyad()
                + "\n   Açıklama: " + aciklama;
        if (!gerekce.isEmpty()) {
            metin = metin + " | Gerekçe: " + gerekce;
        }
        return metin;
    }

    public String getNumara() {
        return numara;
    }

    public Musteri getMusteri() {
        return musteri;
    }

    public BasvuruDurumu getDurum() {
        return durum;
    }

    public boolean kapaliMi() {
        return durum == BasvuruDurumu.OLUMLU || durum == BasvuruDurumu.OLUMSUZ || durum == BasvuruDurumu.IPTAL;
    }

    // Kapalı başvuru değiştirilemesin diye burada hata fırlatıyorum.
    public void acikOlmali() {
        if (kapaliMi()) {
            throw new GecersizIslemException("Başvuru " + numara + " kapalı (" + durum + "), değiştirilemez.");
        }
    }

    @Override
    public void incelemeyeAl() {
        acikOlmali();
        if (durum == BasvuruDurumu.INCELENIYOR) {
            throw new GecersizIslemException("Başvuru zaten inceleniyor.");
        }
        durum = BasvuruDurumu.INCELENIYOR;
    }

    @Override
    public void sonuclandir(boolean olumlu, String gerekce) {
        acikOlmali();
        if (olumlu) {
            durum = BasvuruDurumu.OLUMLU;
        } else {
            if (gerekce.trim().isEmpty()) {
                throw new GecersizIslemException("Olumsuz sonuçta gerekçe zorunludur.");
            }
            durum = BasvuruDurumu.OLUMSUZ;
        }
        this.gerekce = gerekce.trim();
    }

    @Override
    public void iptalEt() {
        acikOlmali();
        durum = BasvuruDurumu.IPTAL;
    }
}
