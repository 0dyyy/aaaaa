/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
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