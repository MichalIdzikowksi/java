package spisWzorceKonstrukcyjne.Fabryka;

public class RaportFabrykaEurostat extends FabrykaRaporty {

    public RaportFabrykaEurostat(String format) {
        super(format);
    }

    @Override
    public RaportStatystycznyOsoby generujRaportOsoby() {
        return new ZestawienieDanychOsobyEurostat(format);
    }

    @Override
    public RaportStatystycznyGospodarstwa generujRaportGospodarstwa() {
        return new ZestawienieGospodarstwaEurostat(format);
    }
}
