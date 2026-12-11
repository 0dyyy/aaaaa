/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pbo.pbo15tugas11gui;

/**
 *
 * @author radit
 */
import java.awt.Component;
import javax.swing.JOptionPane;

public class FormatUtil {

    public static String formatRibuan(double num) {
        String s = String.valueOf((long) num);
        StringBuilder sb = new StringBuilder(s);
        int n = sb.length() - 3;

        while (n > 0) {
            sb.insert(n, ".");
            n -= 3;
        }

        return sb.toString();
    }

    public static int parseRange(String text, String fieldName, int min, int max) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " tidak boleh kosong!");
        }
        int val;
        try {
            val = Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(fieldName + " harus berupa angka bulat!");
        }
        if (val < min || val > max) {
            throw new IllegalArgumentException(
                    fieldName + " harus antara " + min + " - " + max + "!");
        }
        return val;
    }

    public static Integer promptRange(Component parent, String title, String message, int min, int max) {
        while (true) {
            String input = JOptionPane.showInputDialog(parent, message + " (" + min + "-" + max + "):", title, JOptionPane.QUESTION_MESSAGE);
            if (input == null) {
                return null;
            }
            try {
                return parseRange(input, title, min, max);
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(parent, ex.getMessage(), "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static String promptNonEmpty(Component parent, String title, String message) {
        while (true) {
            String input = JOptionPane.showInputDialog(parent, message, title, JOptionPane.QUESTION_MESSAGE);
            if (input == null) {
                return null;
            }
            if (!input.trim().isEmpty()) {
                return input.trim();
            }
            JOptionPane.showMessageDialog(parent, "Input tidak boleh kosong!", "Input Tidak Valid", JOptionPane.ERROR_MESSAGE);
        }
    }
}