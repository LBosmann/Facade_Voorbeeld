package je.applicatie.domain;

public class Main {
    public static void main(String[] args) {
        // ========== MET FACADE (EENVOUDIG/ONTKOPPELD) ==========
        System.out.println("=== MET FACADE ===\n");
        HomeCinemaFacade afstandsbediening = new HomeCinemaFacade();
        afstandsbediening.kijkNetflix();
        
        // ========== ZONDER FACADE (COMPLEX/GEKOPPELD) ==========
//        System.out.println("\n\n=== ZONDER FACADE ===\n");
//        Televisie tv = new Televisie();
//        Soundbar geluid = new Soundbar();
//        Decoder decoder = new Decoder();
//
//        // Gebruiker moet handmatig alles in de juiste volgorde doen
//        System.out.println("--- Start Film Modus ---");
//        tv.zetAan();
//        tv.selecteerHDMI(1);
//
//        geluid.zetAan();
//        geluid.zetVolume(20);
//        geluid.surroundModus();
//
//        decoder.zetAan();
//        decoder.startApp("Netflix");
    }
}