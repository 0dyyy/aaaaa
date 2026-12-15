/*
Nama Program : Mobil.java
Nama : Farrel Eshan Makara Harahap - Raditya Al Fauzan Wasono. - DAFFA SALMANAUFAL ADHYASTA.
NPM : 140810250033 - 140810250042 - 140810250057
Tanggal Buat : 15 Desember 2026
Deskripsi : Class turunan Kendaraan untuk mobil dengan atribut jumlah pintu dan override method jenis serta detail kendaraan.
*/
package pbo.pbo15tugas11gui;
/**
 *
 * @author radit
 */
public class Mobil extends Kendaraan {

    private int jumlahPintu;

    public Mobil() {
        super();
        this.jumlahPintu = 0;
    }

    public Mobil(String noPolisi, int jumlahPintu) {
        super(noPolisi);
        this.jumlahPintu = jumlahPintu;
    }

    public void setJumlahPintu(int jumlahPintu) {
        this.jumlahPintu = jumlahPintu;
    }

    public int getJumlahPintu() {
        return this.jumlahPintu;
    }

    @Override
    public String getJenisKendaraan() {
        return "Mobil";
    }

    @Override
    public String getDetailKendaraan() {
        return this.jumlahPintu + " pintu";
    }
}