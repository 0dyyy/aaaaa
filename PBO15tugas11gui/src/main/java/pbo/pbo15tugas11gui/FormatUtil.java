/*
Nama Program : FormatUtil.java
Nama : Farrel Eshan Makara Harahap - Raditya Al Fauzan Wasono. - DAFFA SALMANAUFAL ADHYASTA.
NPM : 140810250033 - 140810250042 - 140810250057
Tanggal Buat : 15 Desember 2026
Deskripsi : Class utilitas berisi method static untuk memformat angka dengan pemisah ribuan dan memvalidasi input angka dalam rentang tertentu.
*/
package pbo.pbo15tugas11gui;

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