package je.applicatie.domain;

// De Facade
public class HomeCinemaFacade {
    private Televisie tv;
    private Soundbar geluid;
    private Decoder decoder;

    public HomeCinemaFacade() {
        this.tv = new Televisie();
        this.geluid = new Soundbar();
        this.decoder = new Decoder();
    }

    // Eén simpele methode die alle complexiteit verbergt
    public void kijkNetflix() {
        System.out.println("--- Start Film Modus ---");
        tv.zetAan();
        tv.selecteerHDMI(1);
        
        geluid.zetAan();
        geluid.zetVolume(20);
        geluid.surroundModus();
        
        decoder.zetAan();
        decoder.startApp("Netflix");
    }
}
