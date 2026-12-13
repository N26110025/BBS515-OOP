package basvurutakip;

// interface: her başvurunun yapması gereken işlemleri listeledim.
public interface IBasvuruIslemleri {

    void incelemeyeAl();

    void sonuclandir(boolean olumlu, String gerekce);

    void iptalEt();
}
