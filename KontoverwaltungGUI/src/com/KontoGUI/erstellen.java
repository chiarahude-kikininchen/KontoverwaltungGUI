package com.KontoGUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class erstellen {
    private JLabel Kontoart;
    private JTextField Kontoinhaber;
    private JTextField Kontonummer;
    private JTextField BIC;
    private JTextField Limit;
    private JComboBox auswahl;
    private JButton OKButton;
    private JPanel erstellen;
    private JTextField kontostand;
    private final JFrame window = new JFrame("Konto Erstellen");

    public erstellen(ArrayList<kontoklasse> konten) {
        auswahl.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                boolean isGiro = auswahl.getSelectedIndex() == 0;
                Limit.setEnabled(isGiro);
                Limit.setEditable(isGiro);
            }
        });

        OKButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int number = auswahl.getSelectedIndex();
                String inhaber = Kontoinhaber.getText().trim();
                String iban = Kontonummer.getText().trim();
                if (iban.isEmpty() || inhaber.isEmpty()) {
                    JOptionPane.showMessageDialog(erstellen, "Bitte alle Pflichtfelder ausfüllen", "Error", JOptionPane.ERROR_MESSAGE);
                }
                String temp = BIC.getText();
                String geld = kontostand.getText();
                int bic = 0;
                int limit = 0;
                int kontostand = 0;
                try {
                    bic = Integer.parseInt(temp);
                    kontostand = Integer.parseInt(geld);
                    if (number == 0) {
                        String limitInput = Limit.getText();
                        limit = Integer.parseInt(limitInput);
                    }
                    if (!iban.isEmpty() && !inhaber.isEmpty()) {
                        switch (number) {
                            case 0:
                                girokonto newGiro = new girokonto(inhaber, bic, iban, kontostand, limit);
                                konten.add(newGiro);
                                break;
                            case 1:
                                sparkonto newSpar = new sparkonto(inhaber, bic, iban, kontostand);
                                konten.add(newSpar);
                                break;
                            case 2:
                                kreditkonto newKred = new kreditkonto(inhaber, bic, iban, kontostand);
                                konten.add(newKred);
                                break;
                        }
                        JOptionPane.showMessageDialog(erstellen, "Konto erfolgreich erstellt" + "\n Inahaber: " + inhaber + "\n Iban: " + iban + "\n Kontostand: " + kontostand);
                    }

                    window.dispose();
                } catch (NumberFormatException error) {
                    JOptionPane.showMessageDialog(erstellen, "BIC, Limit und Kontostand müssen Zahlen sein", "Error", JOptionPane.ERROR_MESSAGE);
                }


            }
        });
    }

    public void start() {
        SwingUtilities.invokeLater(() -> {
            window.setContentPane(erstellen);
            window.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
            window.pack();
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }
}


