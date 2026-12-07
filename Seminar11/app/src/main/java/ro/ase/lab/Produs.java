package ro.ase.lab;

public class Produs {
    private String denumire;
    private double pret;

    public Produs(String denumire, double pret) {
        this.denumire = denumire;
        this.pret = pret;
    }

    public String getDenumire() { return denumire; }
    public double getPret() { return pret; }

    public String writeInFile() {
        return denumire + "," + pret;
    }

    @Override
    public String toString() {
        return denumire + " - " + pret + " lei";
    }
}
