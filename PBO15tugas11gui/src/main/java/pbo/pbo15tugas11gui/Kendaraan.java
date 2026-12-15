/*
Nama Program : Kendaraan.java
Nama : Farrel Eshan Makara Harahap - Raditya Al Fauzan Wasono. - DAFFA SALMANAUFAL ADHYASTA.
NPM : 140810250033 - 140810250042 - 140810250057
Tanggal Buat : 15 Desember 2026
Deskripsi : Class induk kendaraan yang menyimpan nomor polisi serta method jenis dan detail kendaraan yang akan di-override oleh class turunan.
*/
package pbo.pbo15tugas11gui;

/**
 *
 * @author radit
 */

public class Kendaraan {

    protected String noPolisi;

    public Kendaraan() {
        this.noPolisi = "";
    }

    public Kendaraan(String noPolisi) {
        this.noPolisi = noPolisi;
    }

    public void setNoPolisi(String noPolisi) {
        this.noPolisi = noPolisi;
    }

    public String getNoPolisi() {
        return this.noPolisi;
    }

    public String getJenisKendaraan() {
        return "Kendaraan";
    }

    public String getDetailKendaraan() {
        return "-";
    }
}