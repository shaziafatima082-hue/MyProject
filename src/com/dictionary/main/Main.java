package com.dictionary.main;

import com.dictionary.pl.DictionaryGUI;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new DictionaryGUI().setVisible(true);
        });
    }
}
