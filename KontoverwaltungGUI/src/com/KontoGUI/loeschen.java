package com.KontoGUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class loeschen  {
    private JComboBox auswahl;
    private JButton OKButton;
    private JPanel loeschen;
    private final JFrame window = new JFrame("Konto löschen");

    public loeschen(ArrayList<kontoklasse> konten) {
        String temp;
        for (int i = 1; i <= konten.size(); ++i) {
            temp = konten.get(i - 1).getKontoart().concat(" ").concat(konten.get(i - 1).getKontoinhaber()).concat(" ").concat(konten.get(i - 1).getKontonummer());
            auswahl.addItem(temp);
        }

        OKButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int nummer = auswahl.getSelectedIndex();
                JOptionPane.showMessageDialog(loeschen,
                        konten.get(nummer).getKontoart() + " " + konten.get(nummer).getKontonummer() + " wurde erfolgreich gelöscht!"
                );
                konten.remove(nummer);
                window.dispose();
            }
        });
    }

    public void start(ArrayList<kontoklasse> konten) {
        if (konten.isEmpty()) {
            JOptionPane.showMessageDialog(loeschen,
                    "Keine Konten vorhaden",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            window.dispose();
        } else {
            SwingUtilities.invokeLater(() -> {
                window.setContentPane(loeschen);
                window.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
                window.pack();
                window.setLocationRelativeTo(null);
                window.setVisible(true);
            });
        }
    }
}


