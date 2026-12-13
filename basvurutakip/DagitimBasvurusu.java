package basvurutakip;

// extends ile Basvuru'dan kalıtım aldım, numarası 90'la başlıyor.
public class DagitimBasvurusu extends Basvuru {

    public static final String[] KONULAR = {"Arıza İhbarı", "Trafo İhbarı", "Elektrik Kesintisi", "Sayaç Arızası"};

    // static sayaç: bütün dağıtım başvuruları aynı sayacı kullanıyor.
    private static int sonNumara = 90000000;

    private String konu;
    private String tesisatNo;

    public DagitimBasvurusu(Musteri musteri, String aciklama, String konu, String tesisatNo) {
        super(musteri, aciklama);
        if (tesisatNo.trim().isEmpty()) {
            throw new GecersizIslemException("Tesisat no boş olamaz.");
        }
        this.konu = konu;
        this.tesisatNo = tesisatNo.trim();
        sonNumara++;
        numaraVer("" + sonNumara);
    }

    @Override
    public String getTurAdi() {
        return "Dağıtım";
    }

    // override ettim; polymorphism ile her tür kendini anlatıyor.
    @Override
    public String aciklamaGetir() {
        return ortakBilgi() + "\n   Konu: " + konu + " | Tesisat No: " + tesisatNo;
    }
}
