/*
Nama Program : Truk.java
Nama : Farrel Eshan Makara Harahap - Raditya Al Fauzan Wasono. - DAFFA SALMANAUFAL ADHYASTA.
NPM : 140810250033 - 140810250042 - 140810250057
Tanggal Buat : 15 Desember 2026
Deskripsi : Class turunan Kendaraan untuk truk dengan atribut total beban (kg) dan override method jenis serta detail kendaraan.
*/
package pbo.pbo15tugas11gui;

/**
 *
 * @author radit
 */
public class Truk extends Kendaraan {

    private int totalBeban;

    public Truk() {
        super();
        this.totalBeban = 0;
    }

    public Truk(String noPolisi, int totalBeban) {
        super(noPolisi);
        this.totalBeban = totalBeban;
    }

    public void setTotalBeban(int totalBeban) {
        this.totalBeban = totalBeban;
    }

    public int getTotalBeban() {
        return this.totalBeban;
    }

    @Override
    public String getJenisKendaraan() {
        return "Truk";
    }

    @Override
    public String getDetailKendaraan() {
        return this.totalBeban + " kg";
    }
}