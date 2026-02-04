package je.applicatie.domain;

public class Soundbar {
    public void zetAan() {
        System.out.println("Soundbar: Stroom ingeschakeld.");
    }
    
    public void zetVolume(int niveau) {
        System.out.println("Soundbar: Volume op " + niveau + ".");
    }
    
    public void surroundModus() {
        System.out.println("Soundbar: Surround sound actief.");
    }
}
