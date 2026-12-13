package basvurutakip;

public class Main {

    // Program buradan başlıyor, önce örnek verileri yüklüyorum.
    public static void main(String[] args) {
        BasvuruYonetici yonetici = new BasvuruYonetici();
        ornekVerileriYukle(yonetici);
        Menu menu = new Menu(yonetici);
        menu.baslat();
    }

    private static void ornekVerileriYukle(BasvuruYonetici yonetici) {
        Musteri ayse = new Musteri("100001", "Ayşe", "Demir", "5321112233");
        Musteri mehmet = new Musteri("100002", "Mehmet", "Kaya", "5332223344");
        Musteri zeynep = new Musteri("100003", "Zeynep", "Çelik", "5343334455");
        Musteri tugba = new Musteri("100004", "Tuğba", "Kırtepe", "5376667788");
        Musteri nebi = new Musteri("100005", "Nebi", "Yılmaz", "5387778899");
        yonetici.musteriEkle(ayse);
        yonetici.musteriEkle(mehmet);
        yonetici.musteriEkle(zeynep);
        yonetici.musteriEkle(tugba);
        yonetici.musteriEkle(nebi);

        Basvuru b1 = new DagitimBasvurusu(ayse, "Sokakta elektrik yok", "Arıza İhbarı", "20000001");
        Basvuru b2 = new DagitimBasvurusu(mehmet, "Trafodan uğultu geliyor", "Trafo İhbarı", "20000002");
        Basvuru b3 = new DagitimBasvurusu(zeynep, "Mahallede uzun kesinti", "Elektrik Kesintisi", "20000003");
        Basvuru b4 = new DagitimBasvurusu(tugba, "Sayaç ekranı yanmıyor", "Sayaç Arızası", "20000004");
        b2.incelemeyeAl();
        b3.sonuclandir(true, "Hat onarıldı, enerji verildi.");

        Basvuru b5 = new PerakendeBasvurusu(ayse, "Fatura çok yüksek geldi", "Fatura İtirazı", "3000000001", 250.50);
        Basvuru b6 = new PerakendeBasvurusu(zeynep, "Depozito iadesi istiyorum", "Depozito Bedeli", "3000000003", 400);
        Basvuru b7 = new PerakendeBasvurusu(nebi, "Çağrı merkezi geç döndü", "Müşteri İlişkileri", "3000000005", 0);
        Basvuru b8 = new PerakendeBasvurusu(mehmet, "Borç yapılandırma talebi", "İcralık Dosya", "3000000002", 1500);
        b5.incelemeyeAl();
        b7.sonuclandir(false, "Kayıtlarda gecikme tespit edilmedi.");
        b8.iptalEt();

        yonetici.basvuruEkle(b1);
        yonetici.basvuruEkle(b2);
        yonetici.basvuruEkle(b3);
        yonetici.basvuruEkle(b4);
        yonetici.basvuruEkle(b5);
        yonetici.basvuruEkle(b6);
        yonetici.basvuruEkle(b7);
        yonetici.basvuruEkle(b8);
    }
}
