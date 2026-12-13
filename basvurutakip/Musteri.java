package basvurutakip;

public class Musteri {

    private static final int TELEFON_HANE = 10;

    // Encapsulation: alanları private yaptım, dışarıdan doğrudan erişilemiyor.
    private String musteriNo;
    private String ad;
    private String soyad;
    private String telefon;

    public Musteri(String musteriNo, String ad, String soyad, String telefon) {
        setMusteriNo(musteriNo);
        setAd(ad);
        setSoyad(soyad);
        setTelefon(telefon);
    }

    public String getMusteriNo() {
        return musteriNo;
    }

    public String getAd() {
        return ad;
    }

    public String getSoyad() {
        return soyad;
    }

    public String getTelefon() {
        return telefon;
    }

    // Müşteri no sonradan değişmesin diye setter'ı private yaptım.
    private void setMusteriNo(String musteriNo) {
        if (musteriNo.trim().isEmpty()) {
            throw new GecersizIslemException("Müşteri no boş olamaz.");
        }
        this.musteriNo = musteriNo.trim();
    }

    public void setAd(String ad) {
        if (ad.trim().isEmpty()) {
            throw new GecersizIslemException("Ad boş olamaz.");
        }
        this.ad = ad.trim();
    }

    public void setSoyad(String soyad) {
        if (soyad.trim().isEmpty()) {
            throw new GecersizIslemException("Soyad boş olamaz.");
        }
        this.soyad = soyad.trim();
    }

    // Telefonun 10 hane, 5 ile başlamasını ve rakamları kontrol ediyorum.
    public void setTelefon(String telefon) {
        telefon = telefon.trim();
        if (telefon.length() != TELEFON_HANE || telefon.charAt(0) != '5') {
            throw new GecersizIslemException("Telefon 10 haneli olmalı ve 5 ile başlamalı (örn. 5321234567).");
        }
        for (int i = 0; i < telefon.length(); i++) {
            if (!Character.isDigit(telefon.charAt(i))) {
                throw new GecersizIslemException("Telefon yalnızca rakamlardan oluşmalı.");
            }
        }
        this.telefon = telefon;
    }

    // toString'i override ettim, müşteri tek satırda yazılıyor.
    @Override
    public String toString() {
        return musteriNo + " - " + ad + " " + soyad + " (Tel: " + telefon + ")";
    }
}
