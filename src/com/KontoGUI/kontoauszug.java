package com.KontoGUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class kontoauszug {
    private JPanel auszug;
    private JComboBox auswahl;
    private JButton OKButton;
    private final JFrame window = new JFrame("Kontoauszug");


    public kontoauszug(ArrayList<kontoklasse> konten) {
        String temp;
        for (int i = 1; i <= konten.size(); ++i) {
            temp = konten.get(i - 1).getKontoart().concat(" ").concat(konten.get(i - 1).getKontoinhaber()).concat(" ").concat(konten.get(i - 1).getKontonummer());
            auswahl.addItem(temp);
        }

        OKButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int nummer = auswahl.getSelectedIndex();
                JOptionPane.showMessageDialog(auszug,
                        "Kontotyp: " + konten.get(nummer).getKontoart() +
                                "\n Inhaber: " + konten.get(nummer).getKontoinhaber() +
                                "\n Iban: " + konten.get(nummer).getKontonummer() +
                                "\n BIC: " + konten.get(nummer).getBic() +
                                "\n Kontostand: " + konten.get(nummer).getKontostand()
                );
                window.dispose();
            }
        });
    }

    public void start(ArrayList<kontoklasse> konten) {
        if (konten.isEmpty()) {
            JOptionPane.showMessageDialog(auszug,
                    "Keine Konten vorhaden",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            window.dispose();
        } else {
            SwingUtilities.invokeLater(() -> {
                window.setContentPane(auszug);
                window.setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
                window.pack();
                window.setLocationRelativeTo(null);
                window.setVisible(true);
            });
        }
    }
}
