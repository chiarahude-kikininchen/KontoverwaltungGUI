package com.KontoGUI;

public class sparkonto extends kontoklasse {

    public sparkonto() {
        kontoart = "Sparkonto";
    }

    public sparkonto(String kontoinhaber, int bic, String kontonummer, float kontostand) {
        this.kontoinhaber = kontoinhaber;
        this.bic = bic;
        this.kontonummer = kontonummer;
        this.kontostand = kontostand;
        kontoart = "Sparkonto";
    }

    @Override
    public void einzahlen(float einzahlWert) {
        kontostand += einzahlWert;
    }

    @Override
    public void auszahlen(float auszahlWert) {
        if(kontostand < auszahlWert) {
            System.out.println("Auszahlwert uebersteigt Kontostand!");
        }
        else {
            kontostand -= auszahlWert;

        }
    }
}
