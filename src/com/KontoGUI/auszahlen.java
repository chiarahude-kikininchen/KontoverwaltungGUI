package com.KontoGUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Objects;

public class auszahlen {
    private JPanel auszahlPanel;
    private JComboBox auswahl;
    private JTextField auszahlBetrag;
    private JButton OKButton;
    private final JFrame window = new JFrame("Auszahlen");

    public auszahlen(ArrayList<kontoklasse> konten) {


            String temp;
            for (int i = 1; i <= konten.size(); ++i) {
                temp = konten.get(i - 1).getKontoart().concat(" ").concat(konten.get(i - 1).getKontoinhaber()).concat(" ").concat(konten.get(i - 1).getKontonummer());
                auswahl.addItem(temp);
            }

            OKButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    int nummer = auswahl.getSelectedIndex();
                    String text = auszahlBetrag.getText();
                    try {
                        int betrag = Integer.parseInt(text);
                        if (Objects.equals(konten.get(nummer).getKontoart(), "Kreditkonto")) {
                            JOptionPane.showMessageDialog(auszahlPanel,
                                    "Ausgewähltes Konto darf nicht Kreditkonto sein",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE);
                            ;
                        } else if (Objects.equals(konten.get(nummer).getKontoart(), "Girokonto") && (konten.get(nummer).getKontostand() < konten.get(nummer).getUeberzugsgrenze() + betrag)) {
                            JOptionPane.showMessageDialog(auszahlPanel,
                                    "Überzugsgrenze überschritten",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE);
                            ;
                        } else if (Objects.equals(konten.get(nummer).getKontoart(), "Sparkonto") && (konten.get(nummer).getKontostand() < betrag)) {
                            JOptionPane.showMessageDialog(auszahlPanel,
                                    "Auszahlwert übersteigt Kontostand",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE);
                            ;
                        } else {
                            konten.get(nummer).auszahlen(betrag);
                            JOptionPane.showMessageDialog(auszahlPanel,
                                    "Auszahlung erfolgreich durchgeführt" + "\n   Neuer Kontostand beträgt: " + konten.get(nummer).getKontostand()

                            );
                            window.dispose();

                        }

                    } catch (NumberFormatException error) {
                        JOptionPane.showMessageDialog(auszahlPanel,
                                "Betrag muss eine Zahl sein!",
                                "Syntax Error",
                                JOptionPane.ERROR_MESSAGE);
                        ;
                    }


                }
            });

        }


    public void start(ArrayList<kontoklasse> konten) {
        if (konten.isEmpty()) {
            JOptionPane.showMessageDialog(auszahlPanel,
                    "Keine Konten vorhaden",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            window.dispose();
        } else {
            SwingUtilities.invokeLater(() -> {
                window.setContentPane(auszahlPanel);
                window.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
                window.pack();
                window.setLocationRelativeTo(null);
                window.setVisible(true);

            });


        }

    }
}




