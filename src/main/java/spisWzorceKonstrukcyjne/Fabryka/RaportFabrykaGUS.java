package spisWzorceKonstrukcyjne.Fabryka;

public class RaportFabrykaGUS extends FabrykaRaporty {

    public RaportFabrykaGUS(String format) {
        super(format);
    }

    @Override
    public RaportStatystycznyOsoby generujRaportOsoby() {
        return new ZestawienieDanychOsobyGus(format);
    }

    @Override
    public RaportStatystycznyGospodarstwa generujRaportGospodarstwa() {
        return new ZestawienieGospodarstwaGus(format);
    }
}
