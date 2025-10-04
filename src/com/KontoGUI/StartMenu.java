package com.KontoGUI;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class StartMenu {
    private JButton kontoauszugButton;
    private JButton ueberweisenButton;
    private JButton auszahlenButton;
    private JButton kontoLoeschenButton;
    private JButton kontoErstellenButton;
    private JButton einzahlenButton;
    public JPanel panel1;

    private static final ArrayList<kontoklasse> konten = new ArrayList<>();

    public StartMenu(ArrayList<kontoklasse> konten) {


        auszahlenButton.addActionListener(new ActionListener() {
            @Override
                public void actionPerformed(ActionEvent e) {
                auszahlen program = new auszahlen(konten);
                program.start(konten);
            }

        });
        kontoErstellenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                erstellen program = new erstellen(konten);
                program.start();
            }
        });
        einzahlenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                einzahlen program = new einzahlen(konten);
                program.start(konten);
            }
        });
        kontoLoeschenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loeschen program = new loeschen(konten);
                program.start(konten);
            }
        });
        ueberweisenButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                ueberweisen program = new ueberweisen(konten);
                program.start(konten);
            }
        });

        kontoauszugButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                kontoauszug program = new kontoauszug(konten);
                program.start(konten);
            }
        });

    }

    private void info(String msg) { JOptionPane.showMessageDialog(panel1, msg, "Info", JOptionPane.INFORMATION_MESSAGE); }

    public static void main(String[] args) {
//        girokonto A = new girokonto("Chiara", 123, "AT1200", 1000);
//        sparkonto B = new sparkonto("Lukas", 123, "DE2005", 5000);
//        kreditkonto C = new kreditkonto("Lukas", 123, "AT22005", 5000);
//        konten.add(A);
//        konten.add(B);
//        konten.add(C);
        SwingUtilities.invokeLater(() -> {
            JFrame f = new JFrame("Start Menu");
            f.setContentPane(new StartMenu(konten).panel1);
            f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            f.pack();
            f.setLocationRelativeTo(null);
            f.setVisible(true);
        });


    }




}