/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PBO.WEEK15.aaaaa.PBO15tugas11gui.src.main.java.pbo.pbo15tugas11gui;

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