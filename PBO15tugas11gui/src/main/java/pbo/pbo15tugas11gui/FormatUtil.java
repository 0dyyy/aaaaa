/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PBO.WEEK15.aaaaa.PBO15tugas11gui.src.main.java.pbo.pbo15tugas11gui;

/**
 *
 * @author radit
 */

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
}