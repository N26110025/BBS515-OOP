package basvurutakip;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Menu {

    private Scanner scanner = new Scanner(System.in);
    private BasvuruYonetici yonetici;

    public Menu(BasvuruYonetici yonetici) {
        this.yonetici = yonetici;
    }

    public void baslat() {
        System.out.println("=== Müşteri Başvuru Takip Sistemi ===");
        boolean devam = true;
        while (devam) {
            menuyuYaz();
            String secim = oku("Seçiminiz");
            // try-catch ile hataları yakalıyorum, program çökmüyor.
            try {
                switch (secim) {
                    case "1": musteriEkle(); break;
                    case "2": musterileriListele(); break;
                    case "3": telefonGuncelle(); break;
                    case "4": yeniBasvuru(); break;
                    case "5": listeyiYaz(yonetici.tumBasvurular()); break;
                    case "6": numaraIleAra(); break;
                    case "7": birimeGoreFiltrele(); break;
                    case "8": durumaGoreFiltrele(); break;
                    case "9": incelemeyeAl(); break;
                    case "10": sonuclandir(); break;
                    case "11": iptalEt(); break;
                    case "12": System.out.println(yonetici.birimRaporu()); break;
                    case "13": raporuKaydet(); break;
                    case "0": devam = false; break;
                    default: System.out.println("Menüde olmayan bir seçim yaptınız.");
                }
            } catch (NumberFormatException e) {
                System.out.println("HATA: Sayı girmeniz gerekiyordu (ondalık için nokta kullanın, örn. 250.50).");
            } catch (GecersizIslemException e) {
                System.out.println("HATA: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("HATA: Dosya yazılamadı: " + e.getMessage());
            }
        }
        System.out.println("Program kapandı.");
    }

    private void menuyuYaz() {
        System.out.println();
        System.out.println("1) Müşteri ekle                  8) Duruma göre filtrele");
        System.out.println("2) Müşterileri listele           9) İncelemeye al");
        System.out.println("3) Müşteri telefonu güncelle    10) Sonuçlandır (Olumlu/Olumsuz)");
        System.out.println("4) Yeni başvuru                 11) İptal et");
        System.out.println("5) Tüm başvuruları listele      12) Birim raporu");
        System.out.println("6) Numara ile ara               13) Raporu dosyaya kaydet");
        System.out.println("7) Birime göre filtrele          0) Çıkış");
    }

    private String oku(String soru) {
        System.out.print(soru + ": ");
        return scanner.nextLine().trim();
    }

    private int listedenSec(String[] secenekler) {
        for (int i = 0; i < secenekler.length; i++) {
            System.out.println("  " + (i + 1) + ") " + secenekler[i]);
        }
        int secim = Integer.parseInt(oku("Seçiminiz"));
        if (secim < 1 || secim > secenekler.length) {
            throw new GecersizIslemException("Listede olmayan bir numara seçtiniz.");
        }
        return secim;
    }

    private void musteriEkle() {
        String no = oku("Müşteri no");
        String ad = oku("Ad");
        String soyad = oku("Soyad");
        String telefon = oku("Telefon (10 hane, 5 ile başlar)");
        Musteri musteri = new Musteri(no, ad, soyad, telefon);
        yonetici.musteriEkle(musteri);
        System.out.println("Müşteri eklendi: " + musteri);
    }

    private void musterileriListele() {
        for (Musteri musteri : yonetici.tumMusteriler()) {
            System.out.println("  " + musteri);
        }
    }

    private void telefonGuncelle() {
        Musteri musteri = yonetici.musteriBul(oku("Müşteri no"));
        musteri.setTelefon(oku("Yeni telefon"));
        System.out.println("Telefon güncellendi: " + musteri);
    }

    private void yeniBasvuru() {
        Musteri musteri = yonetici.musteriBul(oku("Müşteri no"));
        String[] birimler = {"Dağıtım", "Perakende"};
        int birim = listedenSec(birimler);
        String aciklama = oku("Kısa açıklama");
        Basvuru basvuru;
        if (birim == 1) {
            String konu = DagitimBasvurusu.KONULAR[listedenSec(DagitimBasvurusu.KONULAR) - 1];
            String tesisatNo = oku("Tesisat no");
            basvuru = new DagitimBasvurusu(musteri, aciklama, konu, tesisatNo);
        } else {
            String konu = PerakendeBasvurusu.KONULAR[listedenSec(PerakendeBasvurusu.KONULAR) - 1];
            String sozlesmeNo = oku("Sözleşme no");
            double tutar = Double.parseDouble(oku("Tutar (TL)"));
            basvuru = new PerakendeBasvurusu(musteri, aciklama, konu, sozlesmeNo, tutar);
        }
        yonetici.basvuruEkle(basvuru);
        System.out.println("Başvuru oluşturuldu. Başvuru No (HB): " + basvuru.getNumara());
    }

    // Polymorphism: her başvuru kendi aciklamaGetir() metoduyla yazılıyor.
    private void listeyiYaz(ArrayList<Basvuru> liste) {
        if (liste.isEmpty()) {
            System.out.println("Kayıt bulunamadı.");
            return;
        }
        for (Basvuru basvuru : liste) {
            System.out.println(basvuru.aciklamaGetir());
        }
    }

    private void numaraIleAra() {
        Basvuru basvuru = yonetici.numaraIleBul(oku("Başvuru No (HB)"));
        System.out.println(basvuru.aciklamaGetir());
    }

    private void birimeGoreFiltrele() {
        String[] birimler = {"Dağıtım", "Perakende"};
        int secim = listedenSec(birimler);
        listeyiYaz(yonetici.birimeGore(birimler[secim - 1]));
    }

    private void durumaGoreFiltrele() {
        BasvuruDurumu[] durumlar = BasvuruDurumu.values();
        String[] adlar = new String[durumlar.length];
        for (int i = 0; i < durumlar.length; i++) {
            adlar[i] = durumlar[i].toString();
        }
        int secim = listedenSec(adlar);
        listeyiYaz(yonetici.durumaGore(durumlar[secim - 1]));
    }

    private void incelemeyeAl() {
        Basvuru basvuru = yonetici.numaraIleBul(oku("Başvuru No (HB)"));
        basvuru.incelemeyeAl();
        System.out.println("Başvuru incelemeye alındı.");
    }

    private void sonuclandir() {
        Basvuru basvuru = yonetici.numaraIleBul(oku("Başvuru No (HB)"));
        basvuru.acikOlmali();
        String[] sonuclar = {"Olumlu", "Olumsuz"};
        int secim = listedenSec(sonuclar);
        String gerekce = oku("Gerekçe (olumsuzda zorunlu)");
        basvuru.sonuclandir(secim == 1, gerekce);
        System.out.println("Başvuru sonuçlandı: " + basvuru.getDurum());
    }

    private void iptalEt() {
        Basvuru basvuru = yonetici.numaraIleBul(oku("Başvuru No (HB)"));
        basvuru.iptalEt();
        System.out.println("Başvuru iptal edildi. Kayıt silinmedi, durumu IPTAL oldu.");
    }

    private void raporuKaydet() throws IOException {
        yonetici.raporuDosyayaKaydet("birim_raporu.txt");
        System.out.println("Rapor birim_raporu.txt dosyasına kaydedildi.");
    }
}
