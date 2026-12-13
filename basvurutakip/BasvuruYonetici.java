package basvurutakip;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

public class BasvuruYonetici {

    // Başvurular için ArrayList, müşteriyi numarayla bulmak için HashMap.
    private ArrayList<Basvuru> basvurular = new ArrayList<>();
    private HashMap<String, Musteri> musteriler = new HashMap<>();

    public void musteriEkle(Musteri musteri) {
        if (musteriler.containsKey(musteri.getMusteriNo())) {
            throw new GecersizIslemException("Bu müşteri no zaten kayıtlı: " + musteri.getMusteriNo());
        }
        musteriler.put(musteri.getMusteriNo(), musteri);
    }

    // Müşteri bulunamazsa null gelir, o zaman hata fırlatıyorum.
    public Musteri musteriBul(String musteriNo) {
        Musteri musteri = musteriler.get(musteriNo.trim());
        if (musteri == null) {
            throw new GecersizIslemException("Müşteri bulunamadı: " + musteriNo);
        }
        return musteri;
    }

    public ArrayList<Musteri> tumMusteriler() {
        return new ArrayList<>(musteriler.values());
    }

    public void basvuruEkle(Basvuru basvuru) {
        basvurular.add(basvuru);
    }

    public ArrayList<Basvuru> tumBasvurular() {
        return basvurular;
    }

    public Basvuru numaraIleBul(String numara) {
        for (Basvuru basvuru : basvurular) {
            if (basvuru.getNumara().equals(numara.trim())) {
                return basvuru;
            }
        }
        throw new GecersizIslemException("Bu numarada başvuru yok: " + numara);
    }

    public ArrayList<Basvuru> birimeGore(String birim) {
        ArrayList<Basvuru> sonuc = new ArrayList<>();
        for (Basvuru basvuru : basvurular) {
            if (basvuru.getTurAdi().equals(birim)) {
                sonuc.add(basvuru);
            }
        }
        return sonuc;
    }

    public ArrayList<Basvuru> durumaGore(BasvuruDurumu durum) {
        ArrayList<Basvuru> sonuc = new ArrayList<>();
        for (Basvuru basvuru : basvurular) {
            if (basvuru.getDurum() == durum) {
                sonuc.add(basvuru);
            }
        }
        return sonuc;
    }

    public String birimRaporu() {
        return "=== BİRİM RAPORU ===\n" + birimSatiri("Dağıtım") + birimSatiri("Perakende");
    }

    private String birimSatiri(String birim) {
        int acik = 0;
        int olumlu = 0;
        int olumsuz = 0;
        int iptal = 0;
        for (Basvuru basvuru : birimeGore(birim)) {
            switch (basvuru.getDurum()) {
                case OLUMLU:
                    olumlu++;
                    break;
                case OLUMSUZ:
                    olumsuz++;
                    break;
                case IPTAL:
                    iptal++;
                    break;
                default:
                    acik++;
            }
        }
        int toplam = acik + olumlu + olumsuz + iptal;
        return birim + ": toplam " + toplam + ", açık " + acik + ", olumlu " + olumlu
                + ", olumsuz " + olumsuz + ", iptal " + iptal + "\n";
    }

    // try-with-resources kullandım, dosya otomatik kapanıyor.
    public void raporuDosyayaKaydet(String dosyaAdi) throws IOException {
        try (FileWriter yazici = new FileWriter(dosyaAdi)) {
            yazici.write(birimRaporu());
            yazici.write("\n=== TÜM BAŞVURULAR ===\n");
            for (Basvuru basvuru : basvurular) {
                yazici.write(basvuru.aciklamaGetir() + "\n");
            }
        }
    }
}
