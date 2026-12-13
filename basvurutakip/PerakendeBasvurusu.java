package basvurutakip;

// extends ile Basvuru'dan kalıtım aldım, numarası 10'la başlıyor.
public class PerakendeBasvurusu extends Basvuru {

    public static final String[] KONULAR = {"Fatura İtirazı", "Depozito Bedeli", "Müşteri İlişkileri", "İcralık Dosya"};

    // static sayaç: bütün perakende başvuruları aynı sayacı kullanıyor.
    private static int sonNumara = 10000000;

    private String konu;
    private String sozlesmeNo;
    private double tutar;

    public PerakendeBasvurusu(Musteri musteri, String aciklama, String konu, String sozlesmeNo, double tutar) {
        super(musteri, aciklama);
        if (sozlesmeNo.trim().isEmpty()) {
            throw new GecersizIslemException("Sözleşme no boş olamaz.");
        }
        if (tutar < 0) {
            throw new GecersizIslemException("Tutar negatif olamaz.");
        }
        this.konu = konu;
        this.sozlesmeNo = sozlesmeNo.trim();
        this.tutar = tutar;
        sonNumara++;
        numaraVer("" + sonNumara);
    }

    @Override
    public String getTurAdi() {
        return "Perakende";
    }

    // override ettim; polymorphism ile her tür kendini anlatıyor.
    @Override
    public String aciklamaGetir() {
        return ortakBilgi() + "\n   Konu: " + konu + " | Sözleşme No: " + sozlesmeNo + " | Tutar: " + tutar + " TL";
    }
}
