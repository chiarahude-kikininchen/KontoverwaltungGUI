package com.KontoGUI;

public class girokonto extends kontoklasse {

    public girokonto() {
        kontoart = "Girokonto";
    }

    public girokonto(String kontoinhaber, int bic, String kontonummer, float kontostand, float limit) {
        this.kontoinhaber = kontoinhaber;
        this.bic = bic;
        this.kontonummer = kontonummer;
        ueberzugsgrenze = limit;
        kontoart = "Girokonto";
        this.kontostand = kontostand;
    }

    // erste methode ^o^
    @Override
    public void einzahlen(float einzahlWert) {
        kontostand += einzahlWert;
    }

    // ZWEITE METHODEEEEEEEEEEEEEE
    @Override
    public void auszahlen(float auszahlWert) {
        float ueberzugsgrenze = 500;
        if(kontostand - auszahlWert < -1 * ueberzugsgrenze) {
            System.out.println("Ueberzugsgrenze ueberschritten!");
        }
        else{
            kontostand -= auszahlWert;
        }
    }
}
