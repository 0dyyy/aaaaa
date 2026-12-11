/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PBO.WEEK15.aaaaa.PBO15tugas11gui.src.main.java.pbo.pbo15tugas11gui;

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