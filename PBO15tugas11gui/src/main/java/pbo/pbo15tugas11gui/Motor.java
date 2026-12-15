/*
Nama Program : Motor.java
Nama : Farrel Eshan Makara Harahap - Raditya Al Fauzan Wasono. - DAFFA SALMANAUFAL ADHYASTA.
NPM : 140810250033 - 140810250042 - 140810250057
Tanggal Buat : 15 Desember 2026
Deskripsi : Class turunan Kendaraan untuk motor dengan atribut kapasitas mesin (cc) dan override method jenis serta detail kendaraan.
*/
package pbo.pbo15tugas11gui;

/**
 *
 * @author radit
 */
public class Motor extends Kendaraan {

    private int cc;

    public Motor() {
        super();
        this.cc = 0;
    }

    public Motor(String noPolisi, int cc) {
        super(noPolisi);
        this.cc = cc;
    }

    public void setCc(int cc) {
        this.cc = cc;
    }

    public int getCc() {
        return this.cc;
    }

    @Override
    public String getJenisKendaraan() {
        return "Motor";
    }

    @Override
    public String getDetailKendaraan() {
        return this.cc + " cc";
    }
}