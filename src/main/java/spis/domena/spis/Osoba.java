package spis.domena.spis;
import spis.domena.Plec;

public class Osoba {
    private String PESEL;
    private String adres;
    private int wiek;
    private Plec plec;
    private String stanCywilny;
    private String krajUrodzenia;
    private String poziomWyksztalcenia;
    private String statusZatrudnienia;
    private String narodowosc;
    private String wyznanie;

    public Osoba(String PESEL, String adres, int wiek, Plec plec, String stanCywilny, String krajUrodzenia,
                 String poziomWyksztalcenia,String statusZatrudnienia, String narodowosc, String wyznanie)
    {
        this.PESEL = PESEL;
        this.adres = adres;
        this.wiek = wiek;
        this.plec = plec;
        this.stanCywilny = stanCywilny;
        this.krajUrodzenia = krajUrodzenia;
        this.poziomWyksztalcenia = poziomWyksztalcenia;
        this.statusZatrudnienia = statusZatrudnienia;
        this.narodowosc = narodowosc;
        this.wyznanie = wyznanie;
    }
public void zapisz()
{
    System.out.println("zapisano");
}

}
