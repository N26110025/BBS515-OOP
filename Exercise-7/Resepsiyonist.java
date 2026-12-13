public class Resepsiyonist extends Calisan {

    private String vardiya;

    public Resepsiyonist(String ad, double maas, String vardiya) {
        super(ad, maas);
        this.vardiya = vardiya;
    }

    @Override
    public void bilgileriYazdir() {
        super.bilgileriYazdir();
        System.out.println("Görev: Resepsiyonist");
        System.out.println("Vardiya: " + vardiya);
    }
}
