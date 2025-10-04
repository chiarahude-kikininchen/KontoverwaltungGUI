package com.KontoGUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Objects;

public class ueberweisen {
    private JComboBox auszahlKonto;
    private JComboBox einzahlKonto;
    private JTextField betrag;
    private JButton OKButton;
    private JPanel ueberweisen;
    private final JFrame window = new JFrame("Überweisen");

    public ueberweisen(ArrayList<kontoklasse> konten) {
        String temp;
        for (int i = 1; i <= konten.size(); ++i) {
            temp = konten.get(i - 1).getKontoart().concat(" ").concat(konten.get(i - 1).getKontoinhaber()).concat(" ").concat(konten.get(i - 1).getKontonummer());
            auszahlKonto.addItem(temp);
            einzahlKonto.addItem(temp);
        }

        OKButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int nummerAuszahl = auszahlKonto.getSelectedIndex();
                int nummerEinzahl = einzahlKonto.getSelectedIndex();
                String text = betrag.getText();

                try {
                    int betrag = Integer.parseInt(text);
                    if (nummerAuszahl == nummerEinzahl) {
                        JOptionPane.showMessageDialog(ueberweisen,
                                "Das gleiche Konto kann nicht 2 mal gewählt werden",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                    else if (Objects.equals(konten.get(nummerAuszahl).getKontoart(), "Kreditkonto")) {
                        JOptionPane.showMessageDialog(ueberweisen,
                                "Es kann kein Geld von einem Kreditkonto überwiesen werden!",
                                "Syntax Error",
                                JOptionPane.ERROR_MESSAGE);
                    }
                    else if ((Objects.equals(konten.get(nummerAuszahl).getKontoart(), "Girokonto") && (konten.get(nummerAuszahl).getKontostand() < konten.get(nummerAuszahl).getUeberzugsgrenze() + betrag) )){
                        JOptionPane.showMessageDialog(ueberweisen,
                                "Überzugsgrenze überschritten",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                    } else if (Objects.equals(konten.get(nummerAuszahl).getKontoart(), "Sparkonto") && (konten.get(nummerAuszahl).getKontostand() < betrag)) {
                        JOptionPane.showMessageDialog(ueberweisen,
                                "Auszahlwert übersteigt Kontostand",
                                "Error",
                                JOptionPane.ERROR_MESSAGE);
                    } else {
                        konten.get(nummerAuszahl).auszahlen(betrag);
                        if (Objects.equals(konten.get(nummerEinzahl).getKontoart(), "Kreditkonto")) {
                            float temp = konten.get(nummerEinzahl).getKontostand();
                            konten.get(nummerEinzahl).einzahlen(betrag);
                            if (temp + betrag > 0) {
                                konten.get(nummerAuszahl).einzahlen(temp + betrag);
                                JOptionPane.showMessageDialog(ueberweisen,
                                        "Es wurden " + (temp + betrag) + "€ zu viel überweisen. Der überflüssige Betrag wird zurück auf " + konten.get(nummerAuszahl).getKontoart() + " " + konten.get(nummerAuszahl).getKontonummer() + " überweisen." +  "\n Kreditkonto " + konten.get(nummerEinzahl).getKontonummer() + " wird gelöscht!"
                                        + "\n Der neue Kontostand auf " + konten.get(nummerAuszahl).getKontoart() + " " + konten.get(nummerAuszahl).getKontonummer() + " beträgt " + konten.get(nummerAuszahl).getKontostand()
                                );
                                konten.remove(nummerEinzahl);

                                window.dispose();
                            }
                            else if (temp + betrag == 0){
                                JOptionPane.showMessageDialog(ueberweisen,
                                        "Überweisung war erfolgreich!" + "\n Kreditkonto " + konten.get(nummerEinzahl).getKontonummer() + " wird gelöscht!"
                                                + "\n Der neue Kontostand auf " + konten.get(nummerAuszahl).getKontoart() + " " + konten.get(nummerAuszahl).getKontonummer() + " beträgt " + konten.get(nummerAuszahl).getKontostand()
                                );
                                konten.remove(nummerEinzahl);

                                window.dispose();
                            }
                            else {
                                JOptionPane.showMessageDialog(ueberweisen,
                                        "Überweisung erfolgreich durchgeführt" +
                                                "\n Der neue Kontostand auf " + konten.get(nummerAuszahl).getKontoart() + " " + konten.get(nummerAuszahl).getKontonummer() + " beträgt " + konten.get(nummerAuszahl).getKontostand() +
                                                "\n Der neue Kontostand auf " + konten.get(nummerEinzahl).getKontoart() + " " + konten.get(nummerEinzahl).getKontonummer() + " beträgt " + konten.get(nummerEinzahl).getKontostand()
                                );
                                window.dispose();
                            }
                        }
                        else {
                            konten.get(nummerEinzahl).einzahlen(betrag);
                            JOptionPane.showMessageDialog(ueberweisen,
                                    "Überweisung erfolgreich durchgeführt" +
                                            "\n Der neue Kontostand auf " + konten.get(nummerAuszahl).getKontoart() + " " + konten.get(nummerAuszahl).getKontonummer() + " beträgt " + konten.get(nummerAuszahl).getKontostand() +
                                            "\n Der neue Kontostand auf " + konten.get(nummerEinzahl).getKontoart() + " " + konten.get(nummerEinzahl).getKontonummer() + " beträgt " + konten.get(nummerEinzahl).getKontostand()
                            );
                            window.dispose();
                        }
                    }


                } catch(NumberFormatException error) {
                    JOptionPane.showMessageDialog(ueberweisen,
                            "Betrag muss eine Zahl sein!",
                            "Syntax Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        });
    }

    public void start (ArrayList<kontoklasse> konten) {

        if (konten.size() <= 1) {
            JOptionPane.showMessageDialog(ueberweisen,
                    "Keine 2 Konten vorhaden",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            window.dispose();
        } else {
            SwingUtilities.invokeLater(() -> {
                window.setContentPane(ueberweisen);
                window.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
                window.pack();
                window.setLocationRelativeTo(null);
                window.setVisible(true);

            });
        }
    }


}
