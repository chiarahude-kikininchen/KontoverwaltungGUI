package com.KontoGUI;

public class kontoklasse {
    protected String kontoinhaber;
    protected int bic;
    protected String kontonummer;
    private int kontofuehrungsbeguehren;
    protected float ueberzugsgrenze;
    protected float kontostand;
    protected String kontoart;

    public kontoklasse() {
        // default
    }

    public kontoklasse(String kontoinhaber, int bic, String kontonummer) {
        this.kontoinhaber = kontoinhaber;
        this.bic = bic;
        this.kontonummer = kontonummer;
    }

    public String getKontoinhaber() {
        return kontoinhaber;
    }

    public int getBic() {
        return bic;
    }

    public String getKontonummer() {
        return kontonummer;
    }

    public int getKontofuehrungsbeguehren() {
        return kontofuehrungsbeguehren;
    }

    public float getUeberzugsgrenze() {
        return ueberzugsgrenze;
    }

    public float getKontostand() {
        return kontostand;
    }

    public String getKontoart() {
        return kontoart;
    }

    public void printKontoAuszug() {
        System.out.println("Kontoinhaber: " + kontoinhaber +
                "\nBLZ: " + bic +
                "\nKontonummer: " + kontonummer +
                "\nKontostand: " + kontostand);
    }

    public void einzahlen(float einzahlWert) {}

    public void auszahlen(float auszahlWert) {}

    public void istKontoNegativ() {}

    public boolean getIstPositiv() { return false; }
}
