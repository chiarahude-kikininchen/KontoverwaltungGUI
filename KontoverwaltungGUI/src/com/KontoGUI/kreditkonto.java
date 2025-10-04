package com.KontoGUI;

public class kreditkonto extends kontoklasse {
    boolean istPositiv;

    public kreditkonto() {
        kontoart = "Kreditkonto";
        istPositiv = false;
    }

    public kreditkonto(String kontoinhaber, int bic, String kontonummer, float kontostand) {
        this.kontoinhaber = kontoinhaber;
        this.bic = bic;
        this.kontonummer = kontonummer;
        this.kontostand = -1 * kontostand;
        kontoart = "Kreditkonto";
        istPositiv = false;
    }
    @Override
    public void istKontoNegativ() {
        if(kontostand >= 0) {
            istPositiv = true;
        }
    }

    @Override
    public boolean getIstPositiv() {
        return istPositiv;
    }

    @Override
    public void auszahlen(float auszahlWert) {
        System.out.println("Auszahlen bei einem Kreditkonto nicht moeglich!");
    }

    @Override
    public void einzahlen(float einzahlWert) {
        float temp = getKontostand();
        kontostand += einzahlWert;
    }
}
