package je.applicatie.domain;

public class Televisie {
    public void zetAan() {
        System.out.println("TV: Scherm gaat aan.");
    }
    
    public void selecteerHDMI(int poort) {
        System.out.println("TV: HDMI ingang " + poort + " geselecteerd.");
    }
}
