package com.KontoGUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Objects;

public class einzahlen {
    private JComboBox auswahl;
    private JTextField einzahlBetrag;
    private JButton OKButton;
    private JPanel einzahlen;
    private final JFrame window = new JFrame("Einzahlen");

    public einzahlen(ArrayList<kontoklasse> konten) {

        String temp;
        for (int i = 1; i <= konten.size(); ++i) {
            temp = konten.get(i - 1).getKontoart().concat(" ").concat(konten.get(i - 1).getKontoinhaber()).concat(" ").concat(konten.get(i - 1).getKontonummer());
            auswahl.addItem(temp);
        }

        OKButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int nummer = auswahl.getSelectedIndex();
                String text = einzahlBetrag.getText();
                try {
                    int betrag = Integer.parseInt(text);
                    if (Objects.equals(konten.get(nummer).getKontoart(), "Kreditkonto")) {
                        float temp = konten.get(nummer).getKontostand();
                        konten.get(nummer).einzahlen(betrag);
                        if (temp + betrag > 0) {
                            JOptionPane.showMessageDialog(einzahlen,
                                    "Bei der Einzahlung wurden " + (temp + betrag) + "€ zu viel eingezahlt." + "\n Kreditkonto " + konten.get(nummer).getKontonummer() + " wird gelöscht!"
                            );
                            konten.remove(nummer);
                            window.dispose();
                        }
                        else if (temp + betrag == 0){
                            JOptionPane.showMessageDialog(einzahlen,
                                    "Schulden wurden beglichen." + "\n Kreditkonto " + konten.get(nummer).getKontonummer() + " wird gelöscht!"
                            );
                            konten.remove(nummer);
                            window.dispose();
                        }
                        else {
                            JOptionPane.showMessageDialog(einzahlen,
                                    "Einzahlung erfolgreich durchgeführt" + "\n   Neuer Kontostand beträgt: " + konten.get(nummer).getKontostand()
                            );
                            window.dispose();
                        }

                    }
                    else {
                        konten.get(nummer).einzahlen(betrag);
                        JOptionPane.showMessageDialog(einzahlen,
                                "Einzahlung erfolgreich durchgeführt" + "\n   Neuer Kontostand beträgt: " + konten.get(nummer).getKontostand()
                        );
                        window.dispose();
                    }
                } catch (NumberFormatException error) {
                    JOptionPane.showMessageDialog(einzahlen,
                            "Betrag muss eine Zahl sein!",
                            "Syntax Error",
                            JOptionPane.ERROR_MESSAGE);
                }


            }
        });
    }
        public void start (ArrayList<kontoklasse> konten) {

            if (konten.isEmpty()) {
                JOptionPane.showMessageDialog(einzahlen,
                        "Keine Konten vorhaden",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                window.dispose();
            } else {
                SwingUtilities.invokeLater(() -> {
                    window.setContentPane(einzahlen);
                    window.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
                    window.pack();
                    window.setLocationRelativeTo(null);
                    window.setVisible(true);

                });
            }
        }
    }






